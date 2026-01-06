package eventListeners;

import beatBox.BeatBox;

import javax.sound.midi.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Objects;

public class EventListenerFactory {

    private Sequencer sequencer;
    private final int[] instruments = {35, 42, 46, 38, 49, 39, 50, 60, 70, 72, 64, 56, 58, 47, 67, 63};

    private Sequence currentSequence;
    private Sequence mySequence;
    private Track track;
    private BeatBox beatBox;

    private StartListener startListener;
    private SaveListener saveListener;
    private StopListener stopListener;
    private LoadListener loadListener;
    private UpTempoListener upTempoListener;
    private DownTempoListener downTempoListener;
    private PlayMineListener playMineListener;
    private MyListSelectionListener listSelectionListener;
    private SendListener sendListener;

    public EventListenerFactory(BeatBox beatBox) {
        this.beatBox = beatBox;
        this.startListener = new StartListener();
        this.saveListener = new SaveListener();
        this.stopListener = new StopListener();
        this.loadListener = new LoadListener();
        this.upTempoListener = new UpTempoListener();
        this.downTempoListener = new DownTempoListener();
        this.playMineListener = new PlayMineListener();
        this.listSelectionListener = new MyListSelectionListener();
        this.sendListener = new SendListener();
    }

    public StartListener getStartListener() {
        return startListener;
    }
    public SaveListener getSaveListener() { return saveListener; }
    public StopListener getStopListener() {
        return stopListener;
    }
    public LoadListener getLoadListener() { return loadListener; }
    public UpTempoListener getUpTempoListener() {
        return upTempoListener;
    }
    public DownTempoListener getDownTempoListener() {
        return downTempoListener;
    }
    public PlayMineListener getPlayMineListener() { return playMineListener; }
    public MyListSelectionListener getListSelectionListener() { return listSelectionListener; }
    public SendListener getSendListener() { return sendListener; }

    private class StartListener implements ActionListener {
        public StartListener() {
            setUpMidi();
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            buildTrackAndStart();
        }
    }

    private class LoadListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            sequencer.stop();
            boolean[] checkboxState = null;
            JFileChooser read = new JFileChooser();
            read.showOpenDialog(beatBox.getMainFrame());
            File file = read.getSelectedFile();
            file = Objects.isNull(file) ? new File("serializedData/Checkbox.ser") : file;
            try {
                FileInputStream fileIn = new FileInputStream(file);
                ObjectInputStream is = new ObjectInputStream(fileIn);
                checkboxState = (boolean[]) is.readObject();
            } catch (IOException | ClassNotFoundException exception) {
                exception.printStackTrace();
            }
            for (int i = 0; i < beatBox.getCheckBoxes().size(); i++) {
                JCheckBox checkBox = beatBox.getCheckBoxes().get(i);
                checkBox.setSelected(checkboxState[i]);
            }
        }
    }

    public class SaveListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            boolean[] checkboxesState = new boolean[256];
            for (int i = 0; i < beatBox.getCheckBoxes().size(); i++) {
                JCheckBox checkBox = beatBox.getCheckBoxes().get(i);
                checkboxesState[i] = checkBox.isSelected();
            }
            JFileChooser saveFile = new JFileChooser();
            saveFile.showSaveDialog(beatBox.getMainFrame());
            File file = saveFile.getSelectedFile();
            file = Objects.isNull(file) ? new File("serializedData/Checkbox.ser") : file;
            try {
                FileOutputStream fileStream = new FileOutputStream(file);
                ObjectOutputStream os = new ObjectOutputStream(fileStream);
                os.writeObject(checkboxesState);
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        }
    }

    private class StopListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            sequencer.stop();
        }
    }

    private class UpTempoListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            float tempoFactor = sequencer.getTempoFactor();
            sequencer.setTempoFactor(tempoFactor * 1.03F);
        }
    }

    private class DownTempoListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            float tempoFactor = sequencer.getTempoFactor();
            sequencer.setTempoFactor(tempoFactor * 0.97F);
        }
    }

    private class MyListSelectionListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                String selected = beatBox.getIncomingList().getSelectedValue();
                if (selected != null) {
                    boolean[] selectedState = beatBox.getSequencesMap().get(selected);
                    changeSequence(selectedState);
                    sequencer.stop();
                    buildTrack();
                }
            }
        }
        private void changeSequence(boolean[] checkboxState) {
            for (int i = 0; i < 256; i++) {
                JCheckBox checkBox = beatBox.getCheckBoxes().get(i);
                checkBox.setSelected(checkboxState[i]);
            }
        }
    }

    private class PlayMineListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (mySequence != null) {
                currentSequence = mySequence;
            }
        }
    }

    private class SendListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            boolean[] checkBoxState = new boolean[256];
            for (int i = 0; i < checkBoxState.length; i++) {
                JCheckBox checkBox = beatBox.getCheckBoxes().get(i);
                checkBoxState[i] = checkBox.isSelected();
            }
            String userName = beatBox.getUserName();
            String message = beatBox.getUserMessage().getText();
            try {
                beatBox.getOutputStream().writeObject(userName + ": " + message);
                beatBox.getOutputStream().writeObject(checkBoxState);
            } catch (IOException exception) {
                exception.printStackTrace();
            }
            beatBox.getUserMessage().setText("");
            beatBox.getUserMessage().setFocusable(true);
        }
    }

    private void setUpMidi() {
        try {
            sequencer = MidiSystem.getSequencer();
            sequencer.open();
            sequencer.setTempoInBPM(120);
            sequencer.setLoopCount(Sequencer.LOOP_CONTINUOUSLY);
            currentSequence = new Sequence(Sequence.PPQ, 4);
        } catch (MidiUnavailableException | InvalidMidiDataException e) {
            e.printStackTrace();
        }
    }

    private void buildTrackAndStart() {
        buildTrack();
        try {
            sequencer.setSequence(currentSequence);
        } catch (InvalidMidiDataException exception) {
            exception.printStackTrace();
        }
        sequencer.start();
    }

    private void buildTrack() {
        int[] trackList;
        currentSequence.deleteTrack(track);
        track = currentSequence.createTrack();
        for (int i = 0; i < instruments.length; i++) {
            trackList = new int[instruments.length];
            int key = instruments[i];
            for (int j = 0; j < instruments.length; j++) {
                JCheckBox c = beatBox.getCheckBoxes().get(j + (instruments.length*i));
                if (c.isSelected())
                    trackList[j] = key;
                else
                    trackList[j] = 0;
            }
            makeTracks(trackList, track);
        }
        track.add(makeEvent(192, 9, 1, 0, 15));
    }

    private void makeTracks(int[] list, Track track) {
        for (int i = 0; i < list.length; i++) {
            int key = list[i];
            if (key != 0) {
                track.add(makeEvent(144, 9, key, 100, i));
                track.add(makeEvent(128, 9, key, 100, i + 1));
            }
        }
        track.add(makeEvent(176, 1, 127, 0, 16));
    }

    private MidiEvent makeEvent(int command, int channel, int one, int two, int tick) {
        MidiEvent event = null;
        try {
            ShortMessage message = new ShortMessage(command, channel, one, two);
            event = new MidiEvent(message, tick);
        } catch (InvalidMidiDataException e) {
            e.printStackTrace();
        }
        return event;
    }
}
