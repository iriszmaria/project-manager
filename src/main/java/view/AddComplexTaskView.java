package view;

import model.Task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class AddComplexTaskView extends JFrame {

    private List<JCheckBox> taskCheckBoxes;
    private JButton submitButton;

    public AddComplexTaskView(List<Task> unassignedTasks) {

        setTitle("Add Complex Task");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);


        JLabel label = new JLabel("Select tasks for complex task:");
        add(label, BorderLayout.NORTH);


        JPanel tasksPanel = new JPanel();
        tasksPanel.setLayout(new BoxLayout(tasksPanel, BoxLayout.Y_AXIS));

        taskCheckBoxes = new ArrayList<>();

        for (Task task : unassignedTasks) {
            JCheckBox checkBox = new JCheckBox(
                    task.getIdTask() + " - " + task.getStatusTask()
            );
            checkBox.putClientProperty("task", task);
            taskCheckBoxes.add(checkBox);
            tasksPanel.add(checkBox);
        }

        JScrollPane scrollPane = new JScrollPane(tasksPanel);
        add(scrollPane, BorderLayout.CENTER);


        submitButton = new JButton("Create Complex Task");
        add(submitButton, BorderLayout.SOUTH);

        setVisible(true);
    }


    public List<Task> getSelectedTasks() {
        List<Task> selectedTasks = new ArrayList<>();

        for (JCheckBox checkBox : taskCheckBoxes) {
            if (checkBox.isSelected()) {
                Task task = (Task) checkBox.getClientProperty("task");
                selectedTasks.add(task);
            }
        }

        return selectedTasks;
    }

    public void addSubmitListener(ActionListener listener) {
        submitButton.addActionListener(listener);
    }

}