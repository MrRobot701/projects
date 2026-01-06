package chapter18.pseudoJINIClone.server.impl;

import chapter18.pseudoJINIClone.Service;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DiceService implements Service {

    private JLabel label;
    private JComboBox<String> numberOfDice;

    @Override
    public JPanel getGuiPanel() {
        JPanel panel = new JPanel();
        JButton button = new JButton("Roll `em!");
        String[] choices = {"1", "2", "3", "4", "5"};
        numberOfDice = new JComboBox<>(choices);
        label = new JLabel("Dice Value Here");
        button.addActionListener(new RollListener());
        panel.add(numberOfDice);
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private class RollListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            StringBuilder diceOutput = new StringBuilder();
            String selection = (String) numberOfDice.getSelectedItem();
            int numberOfDiceToRoll = Integer.parseInt(selection);
            for (int i = 0; i < numberOfDiceToRoll; i++) {
                int r = (int) (Math.random() * 6 + 1);
                diceOutput.append(" ").append(r);
            }
            label.setText(diceOutput.toString());
        }
    }
}
