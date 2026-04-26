package com.TaskFlow_1.MyProject;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        TaskService ArrayTasks = new TaskService(new ArrayList<>());
        try {


            ArrayTasks.addTask("купить молока");
            ArrayTasks.markTasksAsDone(1);
            Task a1 = new Task("апа");
            Task a2 = new Task(a1);
            System.out.println(ArrayTasks.getAllTasks());
            System.out.println(a1.getInfo());
            System.out.println(a2.getInfo());
            System.out.println(Task.getTotalCreated());
        }
        catch (IllegalArgumentException e){
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
