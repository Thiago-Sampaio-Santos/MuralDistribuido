package muraldistribuido.servidor;

import muraldistribuido.model.Mensagem;
import muraldistribuido.util.Log;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

// Realiza a replicação eventual das mensagens entre os nós via sockets TCP
public class Replicador {
    private List<NoDistribuido> nos;

    public Replicador(List<NoDistribuido> nos) {
        this.nos = nos;
    }

    public void replicar(Mensagem msg) {
        for (NoDistribuido no : nos) {
            if (!no.isAtivo()) {
                Log.registrar("[REPLICADOR] Nó " + no.getIdentificador() + " está inativo. Mensagem não enviada.");
                continue;
            }
            try (Socket socket = new Socket("localhost", no.getPorta());
                 PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true)) {

                out.println(msg.getConteudo());
                out.println(msg.getAutor());

                Log.registrar("[REPLICADOR] Mensagem enviada via socket para nó " + no.getIdentificador());

            } catch (IOException e) {
                Log.registrar("[ERRO] Falha ao enviar mensagem para " + no.getIdentificador() + ": " + e.getMessage());
            }
        }
    }
}
