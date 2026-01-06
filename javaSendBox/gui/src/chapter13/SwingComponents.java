package chapter13;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;

public class SwingComponents {

    private static boolean isFocusable;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Different Swing Components");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        JPanel centerPanel = new JPanel();
        JLabel result = new JLabel();
        JLabel label = new JLabel("Your name:");
        JTextField textField = new JTextField(20);
        textField.addActionListener(e -> {
            JTextField source = (JTextField) e.getSource();
            String text = source.getText();
            source.selectAll();
            result.setText(text);
        });
        centerPanel.add(label);
        centerPanel.add(textField);

        JTextArea textArea = new JTextArea(10, 20);
        textArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        JPanel eastPanel = new JPanel();
        eastPanel.add(scrollPane);

        JButton textAreaButton = new JButton("Click me");
        textAreaButton.addActionListener(e -> {
            textArea.append("button clicked ");
            if (isFocusable) {
                textArea.requestFocus();
            }
        });
        centerPanel.add(textAreaButton);
        JButton clearTextAreaButton = new JButton("Clear Area");
        clearTextAreaButton.addActionListener(e -> {
            textArea.setText("");
            if (isFocusable) {
                textArea.requestFocus();
            }
        });
        centerPanel.add(clearTextAreaButton);

        JCheckBox checkBox = new JCheckBox("Request focus");
        checkBox.addItemListener(e -> {
            int stateChange = e.getStateChange();
            isFocusable = stateChange == ItemEvent.SELECTED;
        });
        centerPanel.add(checkBox);

        JList<String> jList = new JList<>(new String[]{"one", "two", "tree", "four", "five"});
        jList.setVisibleRowCount(3);
        jList.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        jList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String word = jList.getSelectedValue();
                textArea.append(word);
                System.out.println(word);
                if (isFocusable) {
                    textArea.requestFocus();
                }
            }
            System.out.println("wow list is adjusting is " + e.getValueIsAdjusting());
        });
        JScrollPane listScrollPane = new JScrollPane(jList);
        listScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        listScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        eastPanel.add(listScrollPane);

        frame.getContentPane().add(BorderLayout.CENTER, centerPanel);
        frame.getContentPane().add(BorderLayout.NORTH, result);
        frame.getContentPane().add(BorderLayout.EAST, eastPanel);

        frame.setVisible(true);
    }
}
