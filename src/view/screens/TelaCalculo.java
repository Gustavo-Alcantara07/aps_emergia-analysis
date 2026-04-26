package view.screens;

import model.SessaoHistorico;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class TelaCalculo extends JPanel {
    private JComboBox<String> comboInsumos;
    private JTextField campoQuantidade;
    private JTextArea log;
    private DefaultCategoryDataset dataset;
    private final Map<String, InsumoInfo> mapaInsumos = new LinkedHashMap<>();

    private double totalR = 0;
    private double totalN = 0;
    private double totalF = 0;

    public TelaCalculo() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JLabel titulo = new JLabel("CALCULADORA DE EMERGIA", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);

        JPanel painelEntrada = new JPanel(new GridLayout(4, 1, 10, 10));
        painelEntrada.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        painelEntrada.setBackground(new Color(30, 30, 30));

        comboInsumos = new JComboBox<>();
        carregarInsumos();

        campoQuantidade = new JTextField();

        JButton btnCalcular = new JButton("CALCULAR");
        btnCalcular.addActionListener(e -> calcularEmergia());

        painelEntrada.add(new JLabel("Selecione o Insumo:"));
        painelEntrada.add(comboInsumos);
        painelEntrada.add(new JLabel("Quantidade (em unidade compatível):"));
        painelEntrada.add(campoQuantidade);

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(titulo, BorderLayout.NORTH);
        painelTopo.add(painelEntrada, BorderLayout.CENTER);
        painelTopo.add(btnCalcular, BorderLayout.EAST);
        add(painelTopo, BorderLayout.NORTH);

        dataset = new DefaultCategoryDataset();
        atualizarGrafico();

        JFreeChart grafico = ChartFactory.createBarChart(
                "Distribuição de Emergia por Tipo",
                "Tipo",
                "Emergia (seJ)",
                dataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL,
                true,
                true,
                false
        );
        ChartPanel painelGrafico = new ChartPanel(grafico);
        add(painelGrafico, BorderLayout.CENTER);

        log = new JTextArea(8, 40);
        log.setEditable(false);
        JScrollPane scroll = new JScrollPane(log);
        scroll.setBorder(BorderFactory.createTitledBorder("Histórico da Sessão"));
        add(scroll, BorderLayout.SOUTH);
    }

    private void carregarInsumos() {
        mapaInsumos.put("Solar",                    new InsumoInfo(1.00e+00, 1, "J"));
        mapaInsumos.put("Água de chuva",            new InsumoInfo(1.50e+05, 1, "kg"));
        mapaInsumos.put("Vento (para secagem)",     new InsumoInfo(3.00e+03, 1, "J"));
        mapaInsumos.put("Água subterrânea",         new InsumoInfo(4.10e+05, 2, "kg"));
        mapaInsumos.put("Grãos de milho",           new InsumoInfo(8.50e+04, 2, "kg"));
        mapaInsumos.put("Grãos de soja",            new InsumoInfo(1.20e+05, 2, "kg"));
        mapaInsumos.put("Grãos de trigo",           new InsumoInfo(9.50e+04, 2, "kg"));
        mapaInsumos.put("Nitrogênio (N)",           new InsumoInfo(4.10e+09, 3, "kg"));
        mapaInsumos.put("Fósforo (P2O5)",           new InsumoInfo(1.70e+10, 3, "kg"));
        mapaInsumos.put("Potássio (K2O)",           new InsumoInfo(8.50e+09, 3, "kg"));
        mapaInsumos.put("Diesel",                   new InsumoInfo(6.60e+04, 3, "litro"));
        mapaInsumos.put("Gasolina",                 new InsumoInfo(5.80e+04, 3, "litro"));
        mapaInsumos.put("Óleo lubrificante",        new InsumoInfo(2.00e+05, 3, "litro"));
        mapaInsumos.put("Mão-de-obra agrícola",     new InsumoInfo(2.00e+06, 3, "hora"));
        mapaInsumos.put("Eletricidade (média BR)",  new InsumoInfo(2.50e+05, 3, "kWh"));

        for (String nome : mapaInsumos.keySet()) {
            comboInsumos.addItem(nome);
        }
    }

    private void calcularEmergia() {
        String nomeSelecionado = (String) comboInsumos.getSelectedItem();
        String qtdTexto = campoQuantidade.getText().trim();

        if (nomeSelecionado == null || qtdTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um insumo e insira uma quantidade.");
            return;
        }

        try {
            double qtd = Double.parseDouble(qtdTexto);
            if (qtd <= 0) throw new NumberFormatException();

            InsumoInfo insumo = mapaInsumos.get(nomeSelecionado);
            double emergia = qtd * insumo.sej;

            switch (insumo.tipoId) {
                case 1 -> totalR += emergia;
                case 2 -> totalN += emergia;
                case 3 -> totalF += emergia;
            }

            SessaoHistorico.registrar(nomeSelecionado, qtd, insumo.unidade, emergia, tipoParaTexto(insumo.tipoId));

            log.append(String.format("Insumo: %s | Quantidade: %.2f %s | Emergia: %.2e sej | Tipo: %s\n",
                    nomeSelecionado, qtd, insumo.unidade, emergia, tipoParaTexto(insumo.tipoId)));

            atualizarGrafico();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe uma quantidade numérica válida e maior que zero.");
        }
    }

    private void atualizarGrafico() {
        dataset.clear();
        dataset.setValue(totalR, "Emergia", "Renovável");
        dataset.setValue(totalN, "Emergia", "Não-renovável");
        dataset.setValue(totalF, "Emergia", "Econômico");
    }

    private String tipoParaTexto(int tipo) {
        return switch (tipo) {
            case 1 -> "Renovável";
            case 2 -> "Não-renovável";
            case 3 -> "Econômico";
            default -> "Desconhecido";
        };
    }

    private static class InsumoInfo {
        double sej;
        int tipoId;
        String unidade;

        InsumoInfo(double sej, int tipoId, String unidade) {
            this.sej = sej;
            this.tipoId = tipoId;
            this.unidade = unidade;
        }
    }
}
