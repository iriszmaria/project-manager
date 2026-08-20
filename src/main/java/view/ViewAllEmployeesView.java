package view;

import model.Employee;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewAllEmployeesView extends JFrame {

    private JList<Employee> employeeList;
    private JButton openButton;

    public ViewAllEmployeesView(List<Employee> employees) {

        setTitle("All Employees");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Select an employee:");
        add(label, BorderLayout.NORTH);

        DefaultListModel<Employee> listModel = new DefaultListModel<>();

        for (Employee emp : employees) {
            listModel.addElement(emp);
        }

        employeeList = new JList<>(listModel);
        employeeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(employeeList), BorderLayout.CENTER);

        openButton = new JButton("Open Employee");
        add(openButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    public Employee getSelectedEmployee() {
        return employeeList.getSelectedValue();
    }


    public void addOpenEmployeeListener(ActionListener listener) {
        openButton.addActionListener(listener);
    }
}