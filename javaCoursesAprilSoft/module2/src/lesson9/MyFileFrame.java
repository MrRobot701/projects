package lesson9;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MyFileFrame extends JFrame {

    private JTextField topTextFile;

    public MyFileFrame() {
        JPanel topPanel = new JPanel();
        JLabel topLabel = new JLabel("Enter file path:");
        topTextFile = new JTextField(20);
        topPanel.add(topLabel);
        topPanel.add(topTextFile);
        getContentPane().add(BorderLayout.NORTH, topPanel);

        JPanel leftPanel = setJPanel();
        getContentPane().add(BorderLayout.WEST, leftPanel);

        JTextArea textArea = new JTextArea(12, 20);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        JPanel scrollPanel = new JPanel();
        scrollPanel.add(scrollPane);
        scrollPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 5));
        getContentPane().add(BorderLayout.EAST, scrollPanel);

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JPanel setJPanel() {
        JPanel leftPanel = new JPanel(new GridLayout(5, 1, 0, 10));
        JButton createButton = new JButton("Create new");
        JButton deleteButton = new JButton("Delete");
        JButton renameButton = new JButton("Rename");
        JButton readButton = new JButton("Read");
        JButton writeButton = new JButton("Write");
        leftPanel.add(createButton);
        leftPanel.add(deleteButton);
        leftPanel.add(renameButton);
        leftPanel.add(readButton);
        leftPanel.add(writeButton);

        setActionListeners(createButton, deleteButton, renameButton);

        JPanel resultPanel = new JPanel();
        resultPanel.add(leftPanel);
        resultPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));

        return resultPanel;
    }

    private void setActionListeners(JButton... buttons) {
        buttons[0].addActionListener(e -> {
            String path = topTextFile.getText().trim();
            if (path.isBlank()) {
                JOptionPane.showMessageDialog(this, "Enter file path!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                File newFile = new File(path);
                try {
                    if (newFile.createNewFile()) {
                        JOptionPane.showMessageDialog(this, "File Created!",
                                "Error", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "File Already Created!",
                                "Error", JOptionPane.INFORMATION_MESSAGE);
                    }

                } catch (IOException exception) {
                    JOptionPane.showMessageDialog(this, "Invalid path!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    exception.printStackTrace();
                }
            }
        });

        buttons[1].addActionListener(e -> {
            String path = topTextFile.getText().trim();
            if (path.isBlank()) {
                JOptionPane.showMessageDialog(this, "Enter file path!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                File fileToDelete = new File(path);
                if (fileToDelete.exists()) {
                    fileToDelete.delete();
                    JOptionPane.showMessageDialog(this, "The file is deleted!",
                            "INFO", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "File does not exist!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        buttons[2].addActionListener(e -> {
            String path = topTextFile.getText().trim();
            if (path.isBlank()) {
                JOptionPane.showMessageDialog(this, "Enter file path!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                File fileToRename = new File(path);
                if (fileToRename.exists()) {
                    String newName = JOptionPane.showInputDialog("Enter New Name:");
                    if (newName != null && !newName.isBlank()) {
                        File newFileName = new File(fileToRename.getParent() + "\\" + newName);
                        fileToRename.renameTo(newFileName);
                        JOptionPane.showMessageDialog(this, "File Renamed!",
                                "Renamed", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "File does not exist!",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }
}
