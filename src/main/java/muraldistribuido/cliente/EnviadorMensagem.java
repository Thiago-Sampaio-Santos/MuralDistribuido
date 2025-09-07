package muraldistribuido.cliente;
// Envia mensagens ao mural através do cliente
public class EnviadorMensagem {
    private Cliente cliente;

    public EnviadorMensagem(Cliente cliente) {
        this.cliente = cliente;
    }

    public void enviar(String conteudo) {
        cliente.enviarMensagem(conteudo);
    }
}
