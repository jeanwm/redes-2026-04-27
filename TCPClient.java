import java.util.Scanner;
import java.net.*;
import java.io.*;

public class TCPClient {
    public static void main(String[] args) throws Exception {
        String serverHost = "10.20.180.17";
        int serverPort = 6789;

        Socket clientSocket = new Socket(serverHost, serverPort);

        PrintWriter outToServer = new PrintWriter(clientSocket.getOutputStream(), true);

        BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String sentence = sc.nextLine();

        outToServer.println(sentence);

        String modifiedSentece = inFromServer.readLine();
        System.out.println("Resposta do servidor: " + modifiedSentece);

        clientSocket.close();
    }
}