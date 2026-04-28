import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        // cria socket na porta 9876 (sem bind manual – construtor já faz)
        DatagramSocket serverSocket = new DatagramSocket(9876);

        byte[] receiveData = new byte[1024];
        byte[] sendData;

        System.out.println("Servidor UDP aguardando na porta 9876...");

        while (true) {
            // 1. prepara pacote para receber
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData, receiveData.length);

            // 2. bloqueia até chegar um datagrama
            serverSocket.receive(receivePacket);

            // 3. extrai a mensagem
            String sentence = new String(receivePacket.getData(),
                    0, receivePacket.getLength());
            System.out.println("Recebido: " + sentence);

            // 4. descobre de onde veio (endereço + porta do cliente)
            InetAddress clientAddress = receivePacket.getAddress();
            int clientPort = receivePacket.getPort();

            // 5. processa e monta resposta
            String capitalized = sentence.toUpperCase();
            sendData = capitalized.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(sendData, sendData.length,
                            clientAddress, clientPort);

            // 6. envia de volta
            serverSocket.send(sendPacket);
        }
    }
}