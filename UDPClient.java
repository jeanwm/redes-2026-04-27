import java.net.*;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        // O.S. escolhe porta efêmera automaticamente
        DatagramSocket clientSocket = new DatagramSocket();

        // endereço do servidor (localhost para teste local)
        InetAddress serverAddress = InetAddress.getByName("10.20.180.17");
        int serverPort = 9876;

        byte[] sendData;
        byte[] receiveData = new byte[1024];

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String sentence = sc.nextLine();

        // 1. empacota e envia
        sendData = sentence.getBytes();
        DatagramPacket sendPacket =
                new DatagramPacket(sendData, sendData.length,
                        serverAddress, serverPort);
        clientSocket.send(sendPacket);

        // 2. aguarda resposta
        DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);
        clientSocket.receive(receivePacket);

        // 3. exibe
        String response = new String(receivePacket.getData(),
                0, receivePacket.getLength());
        System.out.println("Resposta do servidor: " + response);

        clientSocket.close();
    }
}