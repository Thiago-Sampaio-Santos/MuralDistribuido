package muraldistribuido.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// Gera hash SHA-256 para senhas
public class Criptografia {
    public static String gerarHash(String senha) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(senha.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo de hash não encontrado", e);
        }
    }
}
