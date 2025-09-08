package muraldistribuido;

import muraldistribuido.cliente.Autenticador;
import muraldistribuido.cliente.Cliente;
import muraldistribuido.cliente.LeitorMural;
import muraldistribuido.model.Usuario;
import muraldistribuido.servidor.NoDistribuido;
import muraldistribuido.servidor.Reconciliador;
import muraldistribuido.servidor.Replicador;
import muraldistribuido.simulador.SimuladorFalhas;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criação dos nós distribuídos
        NoDistribuido no1 = new NoDistribuido("127.0.0.1", 8080);
        NoDistribuido no2 = new NoDistribuido("127.0.0.2", 8081);
        NoDistribuido no3 = new NoDistribuido("127.0.0.3", 8082);
        List<NoDistribuido> nos = Arrays.asList(no1, no2, no3);

        // Iniciar cada nó em uma thread separada
        new Thread(no1).start();
        new Thread(no2).start();
        new Thread(no3).start();

        // Criar replicador
        Replicador replicador = new Replicador(nos);

        // Iniciar reconciliador automático
        Reconciliador reconciliador = new Reconciliador(nos);
        reconciliador.iniciarReconciliação();

        // ==============================
        // AUTENTICAÇÃO
        // ==============================
        System.out.println("\n=== TESTE DE AUTENTICAÇÃO ===");
        Autenticador autenticador = new Autenticador();
        Usuario thiago = autenticador.autenticar("Thiago", "1234"); // válido
        Usuario hildemar = autenticador.autenticar("Hildemar", "senhaerrada"); // inválido

        Cliente clienteThiago = new Cliente(thiago, replicador);
        Cliente clienteHildemar = new Cliente(hildemar, replicador);

        // Thiago autenticado envia uma mensagem inicial de teste
        clienteThiago.enviarMensagem("Mensagem de teste do Thiago (autenticado com sucesso).");

        // Tentativas de Hildemar (falha esperada)
        clienteHildemar.enviarMensagem("Olá, sou Hildemar! Esta é a primeira mensagem.");
        clienteHildemar.enviarMensagem("Eu não deveria conseguir postar!");

        esperar(2000);

        // ==============================
        // SIMULAÇÃO DE FALHA
        // ==============================
        System.out.println("\n=== SIMULAÇÃO: QUEDA DO NÓ 2 ===");
        SimuladorFalhas.simularQueda(no2);
        clienteThiago.enviarMensagem("Segunda mensagem (nó2 caiu, não vai receber agora).");

        esperar(2000);

        // ==============================
        // RECUPERAÇÃO
        // ==============================
        System.out.println("\n=== RECUPERAÇÃO DO NÓ 2 ===");
        SimuladorFalhas.reconciliar(no2, nos);

        esperar(5000); // dá tempo do Reconciliador automático também agir

        // ==============================
        // LEITURA PÚBLICA
        // ==============================
        System.out.println("\n=== LEITURA PÚBLICA APÓS FALHA E RECUPERAÇÃO ===");
        LeitorMural leitor = new LeitorMural();
        leitor.ler(nos);

        // ==============================
        // ENCERRAMENTO
        // ==============================
        reconciliador.pararReconciliação();
        System.out.println("\n=== EXECUÇÃO CONCLUÍDA ===");
    }

    private static void esperar(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
