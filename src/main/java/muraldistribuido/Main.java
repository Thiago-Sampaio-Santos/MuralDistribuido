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

        // --- AUTENTICAÇÃO ---
        Autenticador autenticador = new Autenticador();
        Usuario thiago = autenticador.autenticar("Thiago", "1234"); // válido
        Usuario Hildemar = autenticador.autenticar("Hildemar", "senhaerrada"); // inválido

        Cliente clienteThiago = new Cliente(thiago, replicador);
        Cliente clienteHildemar = new Cliente(Hildemar, replicador);

        // --- ENVIO DE MENSAGEM INICIAL ---
        clienteHildemar.enviarMensagem("Olá, sou Hildemar! Esta é a primeira mensagem.");
        clienteHildemar.enviarMensagem("Eu não deveria conseguir postar!"); // falha esperada

        esperar(2000);

        // --- SIMULAÇÃO DE FALHA ---
        SimuladorFalhas.simularQueda(no2);
        clienteThiago.enviarMensagem("Segunda mensagem (nó2 caiu, não vai receber agora).");

        esperar(2000);

        // --- RECUPERAÇÃO DO NÓ 2 ---
        SimuladorFalhas.reconciliar(no2, nos);

        esperar(5000); // dá tempo do Reconciliador automático também agir

        // --- LEITURA PÚBLICA ---
        System.out.println("\n=== Leitura pública após falha e recuperação ===");
        LeitorMural leitor = new LeitorMural();
        leitor.ler(nos);

        // --- ENCERRAR RECONCILIADOR ---
        reconciliador.pararReconciliação();

        System.out.println("\n=== Execução concluída ===");
    }

    private static void esperar(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
