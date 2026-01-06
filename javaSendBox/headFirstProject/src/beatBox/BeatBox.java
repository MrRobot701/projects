package beatBox;

import eventListeners.*;
import messageReader.MessageReader;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

public class BeatBox {

    public static final String SERVER_IP = "127.0.0.1";
    public static final int PORT = 4242;
    private static final String[] INSTRUMENT_NAMES = {"Bass Drum", "Closed Hi-Hat", "Open Hi-Hat",
            "Acoustic Snare", "Crash Cymbal", "Hand Clap", "High Tom", "Hi Bongo",
            "Maracas", "Whistle", "Low Congo", "Cowbell", "Vibraslap", "Low-mid Tom",
            "High Agogo", "Open Hi Conga"};

    private ObjectOutputStream outputStream;
    private ObjectInputStream inputStream;
    private HashMap<String, boolean[]> sequencesMap;
    private String userName;

    private JFrame mainFrame;
    private ArrayList<JCheckBox> checkBoxes;
    private JList<String> incomingList;
    private JTextField userMessage;
    private EventListenerFactory factory;

    public static void main(String[] args) {
        new BeatBox();
    }

    public BeatBox() {
        factory = new EventListenerFactory(this);
        sequencesMap = new HashMap<>();
        while (userName == null) {
            userName = JOptionPane.showInputDialog("Enter your nickname");
        }
        setUpGui();
        setNetworking();
    }

    public ArrayList<JCheckBox> getCheckBoxes() {
        return checkBoxes;
    }
    public JFrame getMainFrame() {
        return mainFrame;
    }
    public JList<String> getIncomingList() {
        return incomingList;
    }
    public HashMap<String, boolean[]> getSequencesMap() {
        return sequencesMap;
    }
    public ObjectOutputStream getOutputStream() { return outputStream; }
    public String getUserName() { return userName; }
    public JTextField getUserMessage() { return userMessage; }

    private void setNetworking() {
        try {
            Socket socket = new Socket(SERVER_IP, PORT);
            System.out.println("check 1");
            outputStream = new ObjectOutputStream(socket.getOutputStream());
            System.out.println("check 2");
            inputStream = new ObjectInputStream(socket.getInputStream());
            System.out.println("check 3");
            Thread messageHandler = new Thread(new MessageReader(inputStream, sequencesMap, incomingList));
            System.out.println("check 4");
            messageHandler.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("The Network is set up");
    }

    private void setUpGui() {
        mainFrame = new JFrame("Cyber BeatBox");
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        BorderLayout borderLayout = new BorderLayout();
        JPanel backgroundPanel = new JPanel(borderLayout);
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Box buttonBox = createControlBox();
        Box nameBox = createInstrumentsNameBox();
        JPanel checkBoxPanel = createCheckBoxPanel();

        buttonBox.add(createIncomingList());
        userMessage = new JTextField();
        buttonBox.add(userMessage);

        backgroundPanel.add(BorderLayout.EAST, buttonBox);
        backgroundPanel.add(BorderLayout.WEST, nameBox);
        backgroundPanel.add(BorderLayout.CENTER, checkBoxPanel);
        mainFrame.setContentPane(backgroundPanel);
        mainFrame.pack();
        mainFrame.setVisible(true);
        System.out.println("The Gui is set up");
    }

    private JScrollPane createIncomingList() {
        incomingList = new JList<>();
        incomingList.addListSelectionListener(factory.getListSelectionListener());
        incomingList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return new JScrollPane(incomingList);
    }

    private JPanel createCheckBoxPanel() {
        checkBoxes = new ArrayList<>();
        GridLayout gridLayout = new GridLayout(16, 16);
        gridLayout.setVgap(1);
        gridLayout.setHgap(2);
        JPanel checkBoxPanel = new JPanel(gridLayout);
        for (int i = 0; i < 256; i++) {
            JCheckBox c = new JCheckBox();
            c.setSelected(false);
            checkBoxes.add(c);
            checkBoxPanel.add(c);
        }
        return checkBoxPanel;
    }

    private Box createInstrumentsNameBox() {
        Box nameBox = new Box(BoxLayout.Y_AXIS);
        for (String s : INSTRUMENT_NAMES) {
            nameBox.add(new Label(s));
        }
        return nameBox;
    }

    private Box createControlBox() {
        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton upTempo = new JButton("Tempo Up");
        JButton downTempo = new JButton("Tempo Down");
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");
        JButton clear = new JButton("Clear");
        JButton send = new JButton("Send");
        start.addActionListener(factory.getStartListener());
        stop.addActionListener(factory.getStopListener());
        upTempo.addActionListener(factory.getUpTempoListener());
        downTempo.addActionListener(factory.getDownTempoListener());
        save.addActionListener(factory.getSaveListener());
        load.addActionListener(factory.getLoadListener());
        clear.addActionListener(e -> checkBoxes.forEach(box -> box.setSelected(false)));
        send.addActionListener(factory.getSendListener());
        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        buttonBox.add(start);
        buttonBox.add(stop);
        buttonBox.add(upTempo);
        buttonBox.add(downTempo);
        buttonBox.add(save);
        buttonBox.add(load);
        buttonBox.add(clear);
        buttonBox.add(send);
        return buttonBox;
    }
}
