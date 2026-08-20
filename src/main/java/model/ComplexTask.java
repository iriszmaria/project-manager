package model;

import java.util.ArrayList;
import java.util.List;

public class ComplexTask extends Task {

    private List<Task> list;

    public ComplexTask(int idTask, String statusTask) {
        super(idTask, statusTask);
        list = new ArrayList<>();
    }

    @Override
    public int estimateDuration() {

        int duration = 0;
        for(Task task: this.list){

            duration += task.estimateDuration();

        }
        return duration;
    }

    public void addTask(Task task){

        list.add(task);

    }



}
