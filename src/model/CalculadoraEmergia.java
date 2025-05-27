package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CalculadoraEmergia {
    private double totalRenovavel;
    private double totalNaoRenovavel;
    private double totalEconomico;
    private double emergiaTotal;
    private double uevMedio;

    public CalculadoraEmergia() {
        calcularTotais();
    }

    private void calcularTotais() {
        String sql = "SELECT tipo_id, sej FROM insumos_emergia";
        double somaSej = 0;
        int totalInsumos = 0;

        try (Connection conn = ConectarBD.connect("database/dados_emergia.db");
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int tipo = rs.getInt("tipo_id");
                double sej = rs.getDouble("sej");

                somaSej += sej;
                totalInsumos++;

                switch (tipo) {
                    case 1 -> totalRenovavel += sej;      // R
                    case 2 -> totalNaoRenovavel += sej;   // N
                    case 3 -> totalEconomico += sej;      // F
                }
            }

            emergiaTotal = totalRenovavel + totalNaoRenovavel + totalEconomico;
            uevMedio = (totalInsumos > 0) ? somaSej / totalInsumos : 0;

        } catch (SQLException e) {
            System.err.println("Erro ao acessar dados do banco: " + e.getMessage());
        }
    }

    // Indicadores
    public double getEmergiaTotal() {
        return emergiaTotal;
    }

    public double getEYR() {
        return totalEconomico == 0 ? 0 : emergiaTotal / totalEconomico;
    }

    public double getELR() {
        return totalRenovavel == 0 ? 0 : (totalNaoRenovavel + totalEconomico) / totalRenovavel;
    }

    public double getEIR() {
        double base = totalRenovavel + totalNaoRenovavel;
        return base == 0 ? 0 : totalEconomico / base;
    }

    public double getPercentualRenovavel() {
        return emergiaTotal == 0 ? 0 : (totalRenovavel / emergiaTotal) * 100;
    }

    public double getUEVMedio() {
        return uevMedio;
    }

    // Getters adicionais
    public double getTotalRenovavel() {
        return totalRenovavel;
    }

    public double getTotalNaoRenovavel() {
        return totalNaoRenovavel;
    }

    public double getTotalEconomico() {
        return totalEconomico;
    }
}
