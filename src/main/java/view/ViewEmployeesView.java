package view;

import model.ComplexTask;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewEmployeesView extends JFrame {

    private JButton assignTask;
    private JButton calcWorkDur;
    private JButton modifyStatus;

    private JLabel employeeInfo;
    private JPanel tasksPanel;
    private ButtonGroup tasksGroup;

    private JComboBox<String> unassignedTasksCombo;

    public ViewEmployeesView(int empId, String empName, List<Task> tasks, List<Task> unassignedTasks) {

        setTitle("Employee Tasks");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        employeeInfo = new JLabel("Employee: " + empId + " - " + empName);
        add(employeeInfo, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());

        tasksPanel = new JPanel();
        tasksPanel.setLayout(new BoxLayout(tasksPanel, BoxLayout.Y_AXIS));

        tasksGroup = new ButtonGroup();

        for (Task task : tasks) {
            boolean complex = task instanceof ComplexTask;
            JRadioButton taskButton;
            if(complex) {
                taskButton = new JRadioButton(
                        task.getIdTask() + " - " + task.getStatusTask() + " - Complex"
                );
            }else {
                taskButton = new JRadioButton(
                        task.getIdTask() + " - " + task.getStatusTask() + " - Simple"
                );
            }
            tasksGroup.add(taskButton);
            tasksPanel.add(taskButton);
        }

        JScrollPane scrollPane = new JScrollPane(tasksPanel);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel comboPanel = new JPanel();
        comboPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel comboLabel = new JLabel("Unassigned Tasks:");

        unassignedTasksCombo = new JComboBox<>();

        for (Task task : unassignedTasks) {
            unassignedTasksCombo.addItem(
                    task.getIdTask() + " - " + task.getStatusTask()
            );
        }

        comboPanel.add(comboLabel);
        comboPanel.add(unassignedTasksCombo);

        centerPanel.add(comboPanel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        assignTask = new JButton("Assign task to employee");
        calcWorkDur = new JButton("Calculate Employee Work Duration");
        modifyStatus = new JButton("Modify task status");

        buttonPanel.add(assignTask);
        buttonPanel.add(calcWorkDur);
        buttonPanel.add(modifyStatus);

        add(buttonPanel, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    public String getSelectedTask() {
        for (Component comp : tasksPanel.getComponents()) {
            if (comp instanceof JRadioButton) {
                JRadioButton btn = (JRadioButton) comp;
                if (btn.isSelected()) {
                    return btn.getText();
                }
            }
        }
        return null;
    }

    public String getSelectedUnassignedTask() {
        return (String) unassignedTasksCombo.getSelectedItem();
    }

    public void addAssignTaskListener(ActionListener listener) {
        assignTask.addActionListener(listener);
    }

    public void addCalcWorkDurListener(ActionListener listener) {
        calcWorkDur.addActionListener(listener);
    }

    public void addModifyStatusListener(ActionListener listener) {
        modifyStatus.addActionListener(listener);
    }
}