import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MusicServer {

    public static final int PORT = 4242;

    public static void main(String[] args) {
        MusicServer server = new MusicServer();
        server.start();
    }

    public void start() {
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Server is up");
            MessageManager messageManager = new MessageManager();
            while (true) {
                Socket user = serverSocket.accept();
                System.out.println("New User has connected");
                Thread clientThread = new Thread(new ClientHandler(user, messageManager));
                clientThread.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
