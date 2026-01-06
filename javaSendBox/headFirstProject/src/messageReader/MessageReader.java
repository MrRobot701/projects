package messageReader;

import javax.swing.*;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Vector;

public class MessageReader implements Runnable {

    private final ObjectInputStream inputStream;
    private final Vector<String> listVector;
    private final HashMap<String, boolean[]> sequencesMap;
    private final JList<String> incomingList;

    public MessageReader(ObjectInputStream inputStream,
                         HashMap<String, boolean[]> sequencesMap,
                         JList<String> incomingList) {
        this.inputStream = inputStream;
        this.sequencesMap = sequencesMap;
        this.listVector = new Vector<>();
        this.incomingList = incomingList;
    }

    @Override
    public void run() {
        try {
            Object object;
            boolean[] checkboxState;
            while ((object = inputStream.readObject()) != null) {
                String nameToShow = (String) object;
                checkboxState = (boolean[]) inputStream.readObject();
                sequencesMap.put(nameToShow, checkboxState);
                listVector.add(nameToShow);
                incomingList.setListData(listVector);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
