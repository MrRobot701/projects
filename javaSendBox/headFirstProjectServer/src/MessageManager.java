import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MessageManager {

    private final List<ObjectOutputStream> usersOutputStream;

    public MessageManager() {
        usersOutputStream = new ArrayList<>(10);
    }

    public void subscribe(ObjectOutputStream userOutputStream) {
        usersOutputStream.add(userOutputStream);
    }

    public void unsubscribe(ObjectOutputStream userOutputStream) {
        usersOutputStream.remove(userOutputStream);
    }

    public void notifyAllUsers(Object message, Object object) {
        Iterator<ObjectOutputStream> iterator = usersOutputStream.iterator();
        while (iterator.hasNext()) {
            try {
                ObjectOutputStream outputStream = iterator.next();
                outputStream.writeObject(message);
                outputStream.writeObject(object);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
