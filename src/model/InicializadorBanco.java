package model;

import java.sql.Connection;
import java.sql.Statement;

public class InicializadorBanco {

    public static void criarEstruturaInicial() {
        String url = "database/dados_emergia.db";

        try (Connection conexao = ConectarBD.connect(url);
             Statement stmt = conexao.createStatement()) {

            // Criação das tabelas
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS tipos_insumo (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    codigo TEXT NOT NULL UNIQUE CHECK (codigo IN ('R', 'N', 'F')),
                    descricao TEXT NOT NULL
                );
                """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS categorias_insumo (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL UNIQUE
                );
                """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS insumos_emergia (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL UNIQUE,
                    tipo_id INTEGER NOT NULL,
                    categoria_id INTEGER NOT NULL,
                    nivel_trofico INTEGER DEFAULT 1,
                    sej REAL NOT NULL,
                    unidade TEXT NOT NULL,
                    uev REAL NOT NULL,
                    FOREIGN KEY (tipo_id) REFERENCES tipos_insumo(id),
                    FOREIGN KEY (categoria_id) REFERENCES categorias_insumo(id)
                );
                """);

            // Tipos de insumo
            stmt.execute("""
                INSERT OR IGNORE INTO tipos_insumo (codigo, descricao) VALUES 
                ('R', 'Renovável'),
                ('N', 'Não-renovável'),
                ('F', 'Econômico');
                """);

            // Categorias de insumo
            stmt.execute("""
                INSERT OR IGNORE INTO categorias_insumo (nome) VALUES 
                ('Natural'), ('Fertilizante'), ('Combustível'), ('Humano'),
                ('Produto'), ('Energia');
                """);

            // Insumos com dados reais
            stmt.execute("""
                INSERT OR IGNORE INTO insumos_emergia 
                (nome, tipo_id, categoria_id, nivel_trofico, sej, unidade, uev) VALUES 
                ('Solar', 1, 1, 1, 1.00E+00, 'J', 1.00E+00),
                ('Água de chuva', 1, 1, 1, 1.50E+05, 'kg', 1.50E+05),
                ('Água subterrânea', 2, 1, 1, 4.10E+05, 'kg', 4.10E+05),
                ('Nitrogênio (N)', 3, 2, 2, 4.10E+09, 'kg', 4.10E+09),
                ('Fósforo (P2O5)', 3, 2, 2, 1.70E+10, 'kg', 1.70E+10),
                ('Diesel', 3, 3, 3, 6.60E+04, 'litro', 6.60E+04),
                ('Mão-de-obra agrícola', 3, 4, 2, 2.00E+06, 'hora', 2.00E+06),
                ('Grãos de milho', 2, 5, 2, 8.50E+04, 'kg', 8.50E+04),
                ('Grãos de soja', 2, 5, 2, 1.20E+05, 'kg', 1.20E+05),
                ('Eletricidade (média BR)', 3, 6, 3, 2.50E+05, 'kWh', 2.50E+05),
                ('Potássio (K2O)', 3, 2, 2, 8.50E+09, 'kg', 8.50E+09),
                ('Gasolina', 3, 3, 3, 5.80E+04, 'litro', 5.80E+04),
                ('Óleo lubrificante', 3, 3, 3, 2.00E+05, 'litro', 2.00E+05),
                ('Vento (para secagem)', 1, 1, 1, 3.00E+03, 'J', 3.00E+03),
                ('Grãos de trigo', 2, 5, 2, 9.50E+04, 'kg', 9.50E+04);
                """);

            System.out.println("Banco de dados preparado com sucesso.");

        } catch (Exception e) {
            System.err.println("Erro ao preparar banco de dados: " + e.getMessage());
        }
    }
}
