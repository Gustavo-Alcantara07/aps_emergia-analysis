package view.screens;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaRelatorio extends JPanel {
    private final JTable tabela;
    private final DefaultTableModel modeloTabela;
    private final DefaultCategoryDataset dataset;

    public TelaRelatorio() {
        setLayout(new BorderLayout());

        modeloTabela = new DefaultTableModel(
                new String[]{"Insumo", "Quantidade", "Unidade", "Emergia (sej)", "Tipo"},
                0
        );
        tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        dataset = new DefaultCategoryDataset();

        carregarHistoricoDaSessao();

        JFreeChart grafico = ChartFactory.createBarChart(
                "Histórico de Cálculo por Tipo",
                "Tipo",
                "Emergia (sej)",
                dataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        ChartPanel painelGrafico = new ChartPanel(grafico);

        add(new JLabel("HISTÓRICO DE CÁLCULOS", SwingConstants.CENTER), BorderLayout.NORTH);
        add(scroll, BorderLayout.WEST);
        add(painelGrafico, BorderLayout.CENTER);
    }

    private void carregarHistoricoDaSessao() {
        List<String[]> historico = model.SessaoHistorico.getHistorico();

        double r = 0, n = 0, f = 0;

        for (String[] linha : historico) {
            modeloTabela.addRow(linha);

            double sej = Double.parseDouble(linha[3].replace(",", "."));
            String tipo = linha[4];

            switch (tipo) {
                case "Renovável" -> r += sej;
                case "Não-renovável" -> n += sej;
                case "Econômico" -> f += sej;
            }
        }

        dataset.setValue(r, "Emergia", "Renovável");
        dataset.setValue(n, "Emergia", "Não-renovável");
        dataset.setValue(f, "Emergia", "Econômico");
    }
}