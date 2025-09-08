package muraldistribuido.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Registra eventos no sistema com timestamp e salva em arquivo de log
public class Log {
    public static final String ARQUIVO_LOG = "docs/evidencias/logs.txt"; // Nome do arquivo de log

    public static void registrar(String evento) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String log = "[" + timestamp + "] " + evento;

        System.out.println(log); // Exibe no console

        try (FileWriter writer = new FileWriter(ARQUIVO_LOG, true)) {
            writer.write(log + "\n"); // Salva no arquivo
        } catch (IOException e) {
            System.err.println("Erro ao escrever no log: " + e.getMessage());
        }
    }
}
