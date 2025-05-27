package view.screens;

import model.ConectarBD;
import model.SessaoHistorico;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class TelaCalculo extends JPanel {
    private JComboBox<String> comboInsumos;
    private JTextField campoQuantidade;
    private JTextArea log;
    private DefaultCategoryDataset dataset;
    private Map<String, InsumoInfo> mapaInsumos = new HashMap<>();

    private double totalR = 0;
    private double totalN = 0;
    private double totalF = 0;

    public TelaCalculo() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JLabel titulo = new JLabel("CALCULADORA DE EMERGIA", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);
        add(titulo, BorderLayout.NORTH);

        // Painel lateral de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(4, 1, 10, 10));
        painelEntrada.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        painelEntrada.setBackground(new Color(30, 30, 30));

        comboInsumos = new JComboBox<>();
        carregarInsumosDoBanco();

        campoQuantidade = new JTextField();

        JButton btnCalcular = new JButton("CALCULAR");
        btnCalcular.addActionListener(e -> calcularEmergia());

        painelEntrada.add(new JLabel("Selecione o Insumo:"));
        painelEntrada.add(comboInsumos);
        painelEntrada.add(new JLabel("Quantidade (em unidade compatível):"));
        painelEntrada.add(campoQuantidade);

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelEntrada, BorderLayout.CENTER);
        painelTopo.add(btnCalcular, BorderLayout.EAST);
        add(painelTopo, BorderLayout.NORTH);

        // Dataset do gráfico
        dataset = new DefaultCategoryDataset();
        atualizarGrafico();

        JFreeChart grafico = ChartFactory.createBarChart(
                "Distribuição de Emergia por Tipo",
                "Tipo",
                "Emergia (seJ)",
                dataset
        );
        ChartPanel painelGrafico = new ChartPanel(grafico);
        add(painelGrafico, BorderLayout.CENTER);

        // Área de log
        log = new JTextArea(8, 40);
        log.setEditable(false);
        JScrollPane scroll = new JScrollPane(log);
        scroll.setBorder(BorderFactory.createTitledBorder("Histórico da Sessão"));
        add(scroll, BorderLayout.SOUTH);
    }

    private void carregarInsumosDoBanco() {
        try (Connection con = ConectarBD.connect("database/dados_emergia.db");
             PreparedStatement stmt = con.prepareStatement("SELECT nome, sej, tipo_id, unidade FROM insumos_emergia");
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nome = rs.getString("nome");
                double sej = rs.getDouble("sej");
                int tipo = rs.getInt("tipo_id");
                String unidade = rs.getString("unidade");

                comboInsumos.addItem(nome);
                mapaInsumos.put(nome, new InsumoInfo(sej, tipo, unidade));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar insumos: " + e.getMessage());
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

            // Salvar no histórico
            SessaoHistorico.registrar(nomeSelecionado, qtd, insumo.unidade, emergia, tipoParaTexto(insumo.tipoId));

            log.append(String.format("Insumo: %s | Quantidade: %.2f %s | Emergia: %.2e sej | Tipo: %s\n",
                    nomeSelecionado, qtd, insumo.unidade, emergia, tipoParaTexto(insumo.tipoId)));

            atualizarGrafico();


        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe uma quantidade numérica válida.");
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

    // Classe para armazenar dados dos insumos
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
