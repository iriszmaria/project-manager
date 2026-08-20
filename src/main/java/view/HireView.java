package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HireView extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JButton submitButton;

    public HireView() {

        setTitle("Hire Employee");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));
        setLocationRelativeTo(null);


        add(new JLabel("Id:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        submitButton = new JButton("Submit");
        add(new JLabel());
        add(submitButton);

        setVisible(true);
    }


    public String getId() {
        return idField.getText();
    }

    public String getNameInput() {
        return nameField.getText();
    }

    public void addSubmitListener(ActionListener listener) {
        submitButton.addActionListener(listener);
    }
}