import java.net.*;
import java.io.*;
import java.util.*;

public class ChatServer {
    // lista thread-safe de todos os clientes conectados
    private static final List<PrintWriter> clientes =
            Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(6789);
        System.out.println("Servidor de chat rodando na porta 6789...");

        while (true) {
            Socket socket = serverSocket.accept();
            // cada cliente ganha sua própria thread
            Thread t = new Thread(new ClienteHandler(socket));
            t.setDaemon(true);
            t.start();
        }
    }

    // envia para TODOS os clientes conectados
    static void broadcast(String mensagem) {
        synchronized (clientes) {
            for (PrintWriter pw : clientes) {
                pw.println(mensagem);
            }
        }
    }

    static void adicionarCliente(PrintWriter pw) {
        clientes.add(pw);
    }

    static void removerCliente(PrintWriter pw) {
        clientes.remove(pw);
    }

    // -------------------------------------------------------
    static class ClienteHandler implements Runnable {
        private final Socket socket;

        ClienteHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            PrintWriter out = null;
            String nome = "desconhecido";
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                // primeiro envio é o nome do usuário
                out.println("Digite seu nome: ");
                nome = in.readLine();
                if (nome == null || nome.isBlank()) nome = "Anônimo";

                adicionarCliente(out);
                broadcast("*** " + nome + " entrou no chat ***");
                System.out.println("[+] " + nome + " conectado de "
                        + socket.getInetAddress().getHostAddress());

                String linha;
                while ((linha = in.readLine()) != null) {
                    if (linha.equalsIgnoreCase("/sair")) break;
                    broadcast("[" + nome + "]: " + linha);
                }

            } catch (IOException e) {
                System.out.println("Erro com cliente " + nome + ": " + e.getMessage());
            } finally {
                if (out != null) removerCliente(out);
                broadcast("*** " + nome + " saiu do chat ***");
                System.out.println("[-] " + nome + " desconectado");
                try { socket.close(); } catch (IOException ignored) {}
            }
        }
    }
}