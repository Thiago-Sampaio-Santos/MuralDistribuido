package muraldistribuido.simulador;

import muraldistribuido.model.Mensagem;
import muraldistribuido.servidor.NoDistribuido;
import muraldistribuido.util.Log;

import java.util.List;

// Simula falhas e recuperações de nós no sistema distribuído
public class SimuladorFalhas {
    public static void simularQueda(NoDistribuido no) {
        no.desligar();
        Log.registrar("[FALHA] Nó " + no.getIdentificador() + " foi desligado.");
    }

    public static void reconciliar(NoDistribuido no, List<NoDistribuido> outrosNos) {
        // reinicia em nova Thread
        no.setAtivo(true);
        new Thread(no).start();
        Log.registrar("[RECUPERACAO] Nó " + no.getIdentificador() + " reiniciado.");

        // sincroniza mensagens faltantes
        for (NoDistribuido outro : outrosNos) {
            if (!outro.equals(no)) {
                for (Mensagem msg : outro.getMural()) {
                    if (!no.getMural().contains(msg)) {
                        no.receberMensagem(msg);
                        Log.registrar("[RECUPERACAO] Mensagem restaurada em " + no.getIdentificador());
                    }
                }
            }
        }
    }
}
