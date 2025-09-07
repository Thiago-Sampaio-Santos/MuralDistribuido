package muraldistribuido;

// Armazena configurações globais do sistema distribuído
public class Configuracao {
    public static final int TIMEOUT_RECONCILIACAO_MS = 3000; // Tempo entre reconciliações
    public static final String[] IPS = {"127.0.0.1", "127.0.0.2", "127.0.0.3"}; // IPs dos nós
    public static final int[] PORTAS = {8080, 8081, 8082}; // Portas dos nós
}
