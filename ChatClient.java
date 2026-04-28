import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : "10.20.180.29";
        Socket socket = new Socket(host, 6789);

        BufferedReader inFromServer = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter outToServer = new PrintWriter(
                socket.getOutputStream(), true);

        // Thread de leitura: fica escutando mensagens do servidor
        Thread leitor = new Thread(() -> {
            try {
                String msg;
                while ((msg = inFromServer.readLine()) != null) {
                    System.out.println(msg);
                }
            } catch (IOException e) {
                System.out.println("Conexão encerrada.");
            }
        });
        leitor.setDaemon(true);
        leitor.start();

        // Thread principal: lê teclado e envia
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            outToServer.println(linha);
            if (linha.equalsIgnoreCase("/sair")) break;
        }

        socket.close();
        System.out.println("Você saiu do chat.");
    }
}