package muraldistribuido.cliente;

import muraldistribuido.model.Usuario;
import muraldistribuido.util.Criptografia;

import java.util.HashMap;
import java.util.Map;

// Realiza autenticação básica de usuários usando hash de senha
public class Autenticador {
    private Map<String, String> usuariosRegistrados = new HashMap<>();

    public Autenticador() {
        // Usuários de exemplo
        usuariosRegistrados.put("Thiago", Criptografia.gerarHash("1234"));
        usuariosRegistrados.put("Hildemar", Criptografia.gerarHash("abcd"));
    }

    public Usuario autenticar(String nome, String senha) {
        String hash = Criptografia.gerarHash(senha);
        if (usuariosRegistrados.containsKey(nome) && usuariosRegistrados.get(nome).equals(hash)) {
            return new Usuario(nome, hash);
        }
        return null; // falha de autenticação
    }
}
