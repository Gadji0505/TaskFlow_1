package com.TaskFlow_1.MyProject;

import java.util.ArrayList;

public class TaskService {
    private ArrayList<Task> TaskList;

    public TaskService(ArrayList<Task> taskList) {
        TaskList = taskList;
    }

    public TaskSummary addTask(String title){
        Task task = new Task(title);
        TaskList.add(task);

        return task.toSummary();
    }

    public TaskSummary addTask(String title, Priority priority){
        Task task = new Task(title, priority);
        TaskList.add(task);

        return task.toSummary();
    }

    public StringBuilder getAllTasks(){
        StringBuilder result = new StringBuilder();
        for (Task i : TaskList)
            result.append(i.getInfo()).append("\n");

        return result;
    }

    public Task dilatedId(int id){
        return TaskList.remove(id - 1);
    }

    public boolean markTasksAsDone (int id){
        for (Task i : TaskList){
            if (i.getId() == id){
                return i.setDone(true);
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "com.myproject.TaskService{" +
                "TaskList=" + TaskList +
                '}';
    }
}
