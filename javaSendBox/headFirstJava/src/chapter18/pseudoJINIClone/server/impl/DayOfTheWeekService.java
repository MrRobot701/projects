package chapter18.pseudoJINIClone.server.impl;

import chapter18.pseudoJINIClone.Service;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DayOfTheWeekService implements Service {

    private JLabel outputLabel;
    private JComboBox<String> month;
    private JTextField day;
    private JTextField year;

    @Override
    public JPanel getGuiPanel() {
        JPanel mainPanel = new JPanel();
        JButton button = new JButton("Do it");
        button.addActionListener(new DoItListener());
        outputLabel = new JLabel("date appears here");
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols();
        month = new JComboBox<>(dateFormatSymbols.getMonths());
        day = new JTextField(8);
        year = new JTextField(8);
        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("Month"));
        inputPanel.add(month);
        inputPanel.add(new JLabel("Day"));
        inputPanel.add(day);
        inputPanel.add(new JLabel("Year"));
        inputPanel.add(year);
        mainPanel.add(inputPanel);
        mainPanel.add(button);
        mainPanel.add(outputLabel);
        return mainPanel;
    }

    private class DoItListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int monthNumber = month.getSelectedIndex();
            int dayNumber = Integer.parseInt(day.getText());
            int yearNumber = Integer.parseInt(year.getText());
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.MONTH, monthNumber);
            calendar.set(Calendar.DAY_OF_MONTH, dayNumber);
            calendar.set(Calendar.YEAR, yearNumber);
            Date date = calendar.getTime();
            String dayOfWeek = (new SimpleDateFormat("EEEE")).format(date);
            outputLabel.setText(dayOfWeek);
        }
    }
}
