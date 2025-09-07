package muraldistribuido.cliente;

import muraldistribuido.model.Mensagem;
import muraldistribuido.model.Usuario;
import muraldistribuido.servidor.Replicador;
import muraldistribuido.servidor.NoDistribuido;

import java.util.List;

// Interface principal do cliente que interage com o mural distribuído
public class Cliente {
    private Usuario usuario;
    private Replicador replicador;

    public Cliente(Usuario usuario, Replicador replicador) {
        this.usuario = usuario;
        this.replicador = replicador;
    }

    public void enviarMensagem(String conteudo) {
        if (usuario == null) {
            System.out.println("[ERRO] Usuário não autenticado. Faça login para enviar mensagens.");
            return;
        }
        Mensagem msg = new Mensagem(conteudo, usuario.getNome());
        replicador.replicar(msg);
    }

    public void lerMensagens(List<NoDistribuido> nos) {
        for (NoDistribuido no : nos) {
            System.out.println("Mensagens do nó " + no.getIdentificador() + ":");
            for (Mensagem msg : no.getMural()) {
                System.out.println(msg);
            }
        }
    }
}
