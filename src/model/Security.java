package model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class Security {
    // Gera salt aleatório
    public static String gerarSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    // Gera hash com salt específico
    public static String hashSenha(String senha, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(Base64.getDecoder().decode(salt));
            byte[] hashedPassword = md.digest(senha.getBytes());
            return Base64.getEncoder().encodeToString(hashedPassword);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Falha na criptografia", e);
        }
    }

    // Verifica a senha usando o salt armazenado
    public static boolean verificarSenha(String senhaDigitada, String salt, String hashArmazenado) {
        String hashDigitado = hashSenha(senhaDigitada, salt);
        return hashDigitado.equals(hashArmazenado);
    }
}