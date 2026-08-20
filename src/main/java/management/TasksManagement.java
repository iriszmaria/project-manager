package management;

import model.Employee;
import model.Task;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class TasksManagement implements Serializable {

    public Map<Employee, List<Task>> map;
    public List<Task> unassignedTasks;

    public TasksManagement() {

        map = new HashMap<>();
        unassignedTasks = new ArrayList<>();
    }

    public void addTask(Task task){

        unassignedTasks.add(task);
    }


    public void assignTaskToEmployee(int idEmployee, Task task){
        for(Employee employee : map.keySet()){
            if(employee.getIdEmployee() == idEmployee){
                map.get(employee).add(task);
                unassignedTasks.remove(task);
            }
        }

    }

    public int calculateEmployeeWorkDuration(int idEmployee){

        int duration = 0;
        for(Employee employee: map.keySet()){
            if(employee.getIdEmployee() == idEmployee){
                for(Task task: map.get(employee)){
                    if(task.getStatusTask().equals("Completed"))
                    {
                        duration += task.estimateDuration();
                    }
                }
                break;
            }
        }
        return duration;

    }

    public void modifyTaskStatus(int idEmployee, int idTask){

        for(Employee employee: map.keySet()){
            if(employee.getIdEmployee() == idEmployee){
                for(Task task: map.get(employee)){
                    if(task.getIdTask() == idTask){
                        if(task.getStatusTask().equals("Completed")){
                            task.setStatusTask("Uncompleted");
                            break;
                        }
                        if(task.getStatusTask().equals("Uncompleted")){
                            task.setStatusTask("Completed");
                            break;
                        }
                    }
                }
                break;
            }
        }

    }

    public void hire(int idEmployee, String name){

        for(Employee employee: map.keySet()){

            if(employee.getIdEmployee() == idEmployee) {

                throw new ElementAlreadyFound("This employee is already hired!");

            }
        }

        map.put(new Employee(idEmployee, name), new ArrayList<>());

    }


    public void saveData(String fileName) {
        try {
            FileOutputStream fileOut = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(this);

            out.close();
            fileOut.close();

            System.out.println("Data saved!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static TasksManagement loadData(String fileName) {
        try {
            FileInputStream fileIn = new FileInputStream(fileName);
            ObjectInputStream in = new ObjectInputStream(fileIn);

            TasksManagement data = (TasksManagement) in.readObject();

            in.close();
            fileIn.close();

            return data;

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new TasksManagement();
        }
    }
}
