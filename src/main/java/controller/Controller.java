package controller;

import management.*;
import model.ComplexTask;
import model.Employee;
import model.SimpleTask;
import model.Task;
import view.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Controller {

    private TasksManagement tasksManagement;
    private View mainView;

    public Controller() {
        tasksManagement = TasksManagement.loadData("data.ser");
        mainView = new View();

        initMainView();
    }

    private void initMainView() {

        mainView.addSimpleTaskListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddSimpleTaskView();
            }
        });

        mainView.addComplexTaskListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddComplexTaskView();
            }
        });

        mainView.addHireListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openHireView();
            }
        });

        mainView.addViewEmployeesListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openViewEmployees();
            }
        });
    }


    private void openAddSimpleTaskView() {

        AddSimpleTaskView view = new AddSimpleTaskView();

        view.addSubmitListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(view.getId());
                    int start = Integer.parseInt(view.getStartHour());
                    int end = Integer.parseInt(view.getEndHour());

                    Task task = new SimpleTask(id, "Uncompleted", start, end);
                    tasksManagement.addTask(task);
                    tasksManagement.saveData("data.ser");

                    JOptionPane.showMessageDialog(null, "Simple task added!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input!");
                }
            }
        });
    }


    private void openAddComplexTaskView() {

        if (tasksManagement.unassignedTasks.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No available tasks!");
            return;
        }

        AddComplexTaskView view = new AddComplexTaskView(tasksManagement.unassignedTasks);

        view.addSubmitListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                List<Task> selectedTasks = view.getSelectedTasks();

                if (selectedTasks.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Select at least one task!");
                    return;
                }

                ComplexTask complexTask = new ComplexTask(
                        selectedTasks.get(0).getIdTask(), "Uncompleted"
                );

                for (Task t : selectedTasks) {
                    complexTask.addTask(t);
                }

                tasksManagement.unassignedTasks.removeAll(selectedTasks);
                tasksManagement.addTask(complexTask);
                tasksManagement.saveData("data.ser");

                JOptionPane.showMessageDialog(null, "Complex task created!");
            }
        });
    }


    private void openHireView() {

        HireView view = new HireView();

        view.addSubmitListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(view.getId());
                    String name = view.getNameInput();

                    tasksManagement.hire(id, name);
                    tasksManagement.saveData("data.ser");

                    JOptionPane.showMessageDialog(null, "Employee hired!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
    }


    private void openViewEmployees() {

        if (tasksManagement.map.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No employees!");
            return;
        }

        ViewAllEmployeesView listView = new ViewAllEmployeesView(
                new java.util.ArrayList<>(tasksManagement.map.keySet())
        );

        listView.addOpenEmployeeListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Employee selectedEmployee = listView.getSelectedEmployee();

                if (selectedEmployee == null) {
                    JOptionPane.showMessageDialog(null, "Select an employee!");
                    return;
                }

                List<Task> tasks = tasksManagement.map.get(selectedEmployee);

                ViewEmployeesView view = new ViewEmployeesView(
                        selectedEmployee.getIdEmployee(),
                        selectedEmployee.getName(),
                        tasks,
                        tasksManagement.unassignedTasks
                );

                // 🔹 Assign task
                view.addAssignTaskListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                        String selected = view.getSelectedUnassignedTask();

                        if (selected == null) {
                            JOptionPane.showMessageDialog(null, "Select a task!");
                            return;
                        }

                        int taskId = Integer.parseInt(selected.split(" - ")[0]);

                        for (Task t : tasksManagement.unassignedTasks) {
                            if (t.getIdTask() == taskId) {
                                tasksManagement.assignTaskToEmployee(
                                        selectedEmployee.getIdEmployee(), t
                                );
                                tasksManagement.saveData("data.ser");

                                JOptionPane.showMessageDialog(null, "Task assigned!");
                                break;
                            }
                        }
                    }
                });


                view.addCalcWorkDurListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                        int duration = tasksManagement.calculateEmployeeWorkDuration(
                                selectedEmployee.getIdEmployee()
                        );

                        JOptionPane.showMessageDialog(null, "Work duration: " + duration);
                    }
                });


                view.addModifyStatusListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                        String selected = view.getSelectedTask();

                        if (selected == null) {
                            JOptionPane.showMessageDialog(null, "Select a task!");
                            return;
                        }

                        int taskId = Integer.parseInt(selected.split(" - ")[0]);

                        tasksManagement.modifyTaskStatus(
                                selectedEmployee.getIdEmployee(), taskId
                        );
                        tasksManagement.saveData("data.ser");

                        JOptionPane.showMessageDialog(null, "Status updated!");
                    }
                });
            }
        });
    }
}