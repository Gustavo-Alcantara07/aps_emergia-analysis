package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class SessaoHistorico {
    private static final List<String[]> historico = new ArrayList<>();

    public static void registrar(String nome, double quantidade, String unidade, double sejTotal, String tipo) {
        historico.add(new String[]{
                nome,
                String.format(Locale.US, "%.2f", quantidade),
                unidade,
                String.format(Locale.US, "%.2e", sejTotal),
                tipo
        });
    }

    public static List<String[]> getHistorico() {
        return historico;
    }
}
