package model;

import java.sql.*;

public class UsuarioParaBD {
    private static final String TABELA = "usuarios";

    public static boolean cadastrar(Usuario usuario) {
        String sqlInsert = "INSERT INTO usuarios (nome, cpf_cnpj, telefone, email, salt, senha_hash) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlCheck = "SELECT id FROM usuarios WHERE cpf_cnpj = ? OR email = ?";

        try (Connection conexao = ConectarBD.connect("database/dados_emergia.db")) {
            if (conexao == null) {
                System.err.println("Conexão com o banco de dados falhou.");
                return false;
            }

            try (PreparedStatement checkStmt = conexao.prepareStatement(sqlCheck)) {
                checkStmt.setString(1, usuario.getCpfCnpj());
                checkStmt.setString(2, usuario.getEmail());
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    System.err.println("CPF/CNPJ ou e-mail já cadastrado.");
                    return false;
                }
            }

            String salt = Security.gerarSalt();
            String senhaHash = Security.hashSenha(usuario.getSenhaHash(), salt);

            try (PreparedStatement pstmt = conexao.prepareStatement(sqlInsert)) {
                pstmt.setString(1, usuario.getNome());
                pstmt.setString(2, usuario.getCpfCnpj());
                pstmt.setString(3, usuario.getTelefone());
                pstmt.setString(4, usuario.getEmail());
                pstmt.setString(5, salt);
                pstmt.setString(6, senhaHash);
                pstmt.executeUpdate();
                return true;
            }

        } catch (SQLException e) {
            System.err.println("Erro no cadastro: " + e.getMessage());
            return false;
        }
    }

    public static Usuario login(String email, String senha) {
        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try (Connection conexao = ConectarBD.connect("database/dados_emergia.db")) {
            if (conexao == null) {
                System.err.println("Conexão com o banco de dados falhou.");
                return null;
            }

            try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
                pstmt.setString(1, email);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    String salt = rs.getString("salt");
                    String senhaHashSalva = rs.getString("senha_hash");

                    if (Security.verificarSenha(senha, salt, senhaHashSalva)) {
                        Usuario usuario = new Usuario(
                                rs.getString("nome"),
                                rs.getString("cpf_cnpj"),
                                rs.getString("telefone"),
                                rs.getString("email"),
                                senhaHashSalva
                        );
                        usuario.setId(rs.getInt("id"));
                        return usuario;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro no login: " + e.getMessage());
        }

        return null;
    }

    public static boolean verificarUsuario(String nome, String email, String cpfCnpj) {
        String sql = "SELECT id FROM usuarios WHERE nome = ? AND email = ? AND cpf_cnpj = ?";
        try (Connection conexao = ConectarBD.connect("database/dados_emergia.db");
             PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, email);
            pstmt.setString(3, cpfCnpj);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Erro na verificação de usuário: " + e.getMessage());
            return false;
        }
    }

    public static boolean redefinirSenha(String email, String novaSenha) {
        String salt = Security.gerarSalt();
        String senhaHash = Security.hashSenha(novaSenha, salt);
        String sql = "UPDATE usuarios SET salt = ?, senha_hash = ? WHERE email = ?";

        try (Connection conexao = ConectarBD.connect("database/dados_emergia.db");
             PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, salt);
            pstmt.setString(2, senhaHash);
            pstmt.setString(3, email);
            int atualizado = pstmt.executeUpdate();
            return atualizado > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao redefinir senha: " + e.getMessage());
            return false;
        }
    }
}
