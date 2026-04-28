import java.net.*;
import java.io.*;

public class TCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket welcomeSocket = new ServerSocket(6789);
        System.out.println("Servidor TCP aguardando na porta 6789...");

        while (true) {
            Socket connectionSocket = welcomeSocket.accept();
            System.out.println("Cliente conectado:" + connectionSocket.getInetAddress().getHostAddress());

            BufferedReader inFromClient = new BufferedReader(new InputStreamReader(connectionSocket.getInputStream()));

            PrintWriter outToClient = new PrintWriter(connectionSocket.getOutputStream(), true);

            String clientSentence = inFromClient.readLine();
            System.out.println("recebido:" + clientSentence);

            String capitalizeSentence = clientSentence.toUpperCase();
            outToClient.println(capitalizeSentence);

            connectionSocket.close();
        }
    }
}