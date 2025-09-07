package muraldistribuido.servidor;

import muraldistribuido.model.Mensagem;
import muraldistribuido.util.Log;

import java.util.*;
import java.util.concurrent.*;

// Executa reconciliação periódica entre os nós para garantir consistência eventual
public class Reconciliador {
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final List<NoDistribuido> nos;

    public Reconciliador(List<NoDistribuido> nos) {
        this.nos = nos;
    }

    public void iniciarReconciliação() {
        Log.registrar("[INFO] Iniciando reconciliação automática");
        scheduler.scheduleAtFixedRate(() -> {
            Log.registrar("[INFO] Executando reconciliação...");
            reconciliar(nos);
        }, 0, 3000, TimeUnit.MILLISECONDS); // 3 segundos, pode usar Configuracao.TIMEOUT_RECONCILIACAO_MS
    }

    public void pararReconciliação() {
        scheduler.shutdown();
        Log.registrar("[INFO] Reconciliação encerrada.");
    }

    private void reconciliar(List<NoDistribuido> nos) {
        Set<Mensagem> todasMensagens = new HashSet<>();

        for (NoDistribuido no : nos) {
            todasMensagens.addAll(no.getMural());
        }

        for (NoDistribuido no : nos) {
            for (Mensagem msg : todasMensagens) {
                if (!no.getMural().contains(msg)) {
                    no.receberMensagem(msg);
                    Log.registrar("[RECONCILIACAO] Mensagem sincronizada com nó " + no.getIdentificador());
                }
            }
        }

        Log.registrar("[INFO] Reconciliação concluída");
    }
}
