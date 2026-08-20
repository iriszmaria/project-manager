package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AddSimpleTaskView extends JFrame {

    private JTextField idField;
    private JTextField startHourField;
    private JTextField endHourField;
    private JButton submitButton;

    public AddSimpleTaskView() {

        setTitle("Add Simple Task");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);


        add(new JLabel("Id:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Start Hour:"));
        startHourField = new JTextField();
        add(startHourField);

        add(new JLabel("End Hour:"));
        endHourField = new JTextField();
        add(endHourField);


        submitButton = new JButton("Submit");
        add(new JLabel());
        add(submitButton);

        setVisible(true);
    }


    public String getId() {
        return idField.getText();
    }

    public String getStartHour() {
        return startHourField.getText();
    }

    public String getEndHour() {
        return endHourField.getText();
    }

    public void addSubmitListener(ActionListener listener) {
        submitButton.addActionListener(listener);
    }
}