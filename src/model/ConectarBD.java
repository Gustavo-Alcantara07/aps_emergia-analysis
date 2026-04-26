
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBD {

    public static Connection connect(String caminho_bd) {
        Connection conexao = null;
        try {
            String url = "jdbc:sqlite:" + caminho_bd;
            conexao = DriverManager.getConnection(url);
            System.out.println("Conexão com o BD estabelecida.");

        } catch (SQLException e) {
            System.err.println("Erro ao conectar: " + e.getMessage());
        }
        return conexao;
    }
}
