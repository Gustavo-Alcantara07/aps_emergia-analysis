
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConectarBD {

    public static Connection connect(String caminho_bd) {
        Connection conexao = null;
        try {
            String url = "jdbc:sqlite:" + caminho_bd;
            conexao = DriverManager.getConnection(url);
            System.out.println("Conexão com o BD estabelecida.");

            String sqlCreate = "CREATE TABLE IF NOT EXISTS usuarios (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nome TEXT NOT NULL," +
                    "cpf_cnpj TEXT UNIQUE NOT NULL," +
                    "telefone TEXT NOT NULL," +
                    "email TEXT UNIQUE NOT NULL," +
                    "salt TEXT NOT NULL," +
                    "senha_hash TEXT NOT NULL)";
            Statement stmt = conexao.createStatement();
            stmt.execute(sqlCreate);

        } catch (SQLException e) {
            System.err.println("Erro ao conectar: " + e.getMessage());
        }
        return conexao;
    }
}
