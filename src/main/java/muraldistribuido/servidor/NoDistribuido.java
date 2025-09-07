package muraldistribuido.servidor;

import muraldistribuido.model.Mensagem;
import muraldistribuido.util.Log;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

// Representa um nó do sistema distribuído que armazena e replica mensagens
public class NoDistribuido implements Runnable {
    private String ip;
    private int porta;
    private List<Mensagem> mural;
    private boolean ativo = true;
    private ServerSocket serverSocket;

    public NoDistribuido(String ip, int porta) {
        this.ip = ip;
        this.porta = porta;
        this.mural = new ArrayList<>();
    }

    @Override
    public void run() {
        try (ServerSocket ss = new ServerSocket(porta)) {
            this.serverSocket = ss;
            Log.registrar("[SERVIDOR] Nó iniciado em " + getIdentificador());

            while (ativo) {
                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                    String conteudo = in.readLine();
                    String autor = in.readLine();

                    if (conteudo != null && autor != null) {
                        Mensagem msg = new Mensagem(conteudo, autor);
                        receberMensagem(msg);
                    }
                } catch (IOException e) {
                    if (ativo) {
                        Log.registrar("[ERRO] Falha ao receber mensagem: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            Log.registrar("[INFO] Servidor encerrado no nó " + getIdentificador());
        }
    }

    public void receberMensagem(Mensagem msg) {
        mural.add(msg);
        Log.registrar("[" + getIdentificador() + "] Mensagem recebida: " + msg);
    }

    public List<Mensagem> getMural() {
        return mural;
    }

    public String getIdentificador() {
        return ip + ":" + porta;
    }

    public int getPorta() {
        return porta;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // Desliga o nó fechando o ServerSocket
    public void desligar() {
        this.ativo = false;
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            Log.registrar("[ERRO] Falha ao encerrar servidor: " + e.getMessage());
        }
    }
}
