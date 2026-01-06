package chapter18.pseudoJINIClone.server.impl;

import chapter18.pseudoJINIClone.Service;

import javax.sound.midi.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MiniMusicService implements Service {

    private MyDrawPanel myDrawPanel;

    @Override
    public JPanel getGuiPanel() {
        JPanel mainPanel = new JPanel();
        myDrawPanel = new MyDrawPanel();
        JButton playButton = new JButton("Play It");
        playButton.addActionListener(new PlayListener());
        mainPanel.add(myDrawPanel);
        mainPanel.add(playButton);
        return mainPanel;
    }

    private class PlayListener implements ActionListener {

        private Sequencer sequencer;

        public PlayListener() {
           try {
               sequencer = MidiSystem.getSequencer();
               sequencer.open();
               sequencer.addControllerEventListener(myDrawPanel, new int[]{127});
           } catch (MidiUnavailableException exception) {
               exception.printStackTrace();
           }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                Sequence sequence = new Sequence(Sequence.PPQ, 4);
                Track track = sequence.createTrack();
                for (int i = 0; i < 100; i+=4) {
                    int repeatNumber = (int) (Math.random()*50 + 1);
                    if (repeatNumber < 0.75*51) {
                        track.add(makeEvent(144, 1, repeatNumber, 100, i));
                        track.add(makeEvent(176, 1, 127, 0, i));
                        track.add(makeEvent(128, 1, repeatNumber, 100, i + 2));
                    }
                }
                sequencer.setSequence(sequence);
                sequencer.start();
                sequencer.setTempoInBPM(220);
            } catch (InvalidMidiDataException exception) {
                exception.printStackTrace();
            }
        }

        public MidiEvent makeEvent(int command, int channel, int one, int two, int tick) {
            MidiEvent event = null;
            try {
                ShortMessage message = new ShortMessage();
                message.setMessage(command, channel, one, tick);
                event = new MidiEvent(message, tick);
            } catch (InvalidMidiDataException e) {
                e.printStackTrace();
            }
            return event;
        }
    }

    private static class MyDrawPanel extends JPanel implements ControllerEventListener {

        private boolean msg = false;

        @Override
        public void controlChange(ShortMessage event) {
            msg = true;
            repaint();
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(300, 300);
        }

        @Override
        public void paintComponent(Graphics graphics) {
            if (msg) {
                Random random = new Random();
                int r = random.nextInt(256);
                int g = random.nextInt(256);
                int b = random.nextInt(256);
                graphics.setColor(new Color(r, g, b));
                int height = random.nextInt(120) + 10;
                int width = random.nextInt(120) + 10;
                int x = random.nextInt(40) + 10;
                int y = random.nextInt(40) + 10;
                graphics.fillRect(x, y, width, height);
                msg = false;
            }
        }
    }
}
