import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final MessageManager manager;
    private ObjectInputStream userInputStream;
    private ObjectOutputStream userOutputStream;


    public ClientHandler(Socket socket, MessageManager manager) {
        this.manager = manager;
        try {
            userInputStream = new ObjectInputStream(socket.getInputStream());
            userOutputStream = new ObjectOutputStream(socket.getOutputStream());
            this.manager.subscribe(userOutputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        Object message;
        Object object;
        try {
            while ((message = userInputStream.readObject()) != null) {
                System.out.println(message);
                object = userInputStream.readObject();
                manager.notifyAllUsers(message, object);
            }
        } catch (IOException | ClassNotFoundException e) {
            manager.unsubscribe(userOutputStream);
            System.out.println("User has disconnected");
            //e.printStackTrace();
        }
    }
}
