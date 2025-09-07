package muraldistribuido.model;

import java.time.LocalDateTime;

// Essa classe representa uma mensagem postada no mural
public class Mensagem {
    private String conteudo;
    private String autor;
    private LocalDateTime timestamp;

    public Mensagem(String conteudo, String autor) {
        this.conteudo = conteudo;
        this.autor = autor;
        this.timestamp = LocalDateTime.now();
    }

    public String getConteudo() {
        return conteudo;
    }

    public String getAutor() {
        return autor;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + autor + ": " + conteudo;
    }
}
