package muraldistribuido.cliente;

import muraldistribuido.servidor.NoDistribuido;

import java.util.List;

// Lê mensagens do mural distribuído sem exigir autenticação
public class LeitorMural {
    public void ler(List<NoDistribuido> nos) {
        for (NoDistribuido no : nos) {
            System.out.println("Mensagens do nó " + no.getIdentificador() + ":");
            for (var msg : no.getMural()) {
                System.out.println(msg);
            }
        }
    }
}
