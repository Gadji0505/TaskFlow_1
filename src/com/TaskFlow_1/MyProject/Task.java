package com.TaskFlow_1.MyProject;

import java.util.Objects;

public class Task {
    private static int count;
    private final int id;
    private String name;
    private boolean done;
    private Priority priority;

    public Task(String name, Priority priority){
        count++;
        this.id = count;
        this.name = name;
        this.priority = priority;
    }

    public Task(String name) {
        count++;
        this.id = count;
        this.name = name;

    }

    public Task (Task other){
        this(other.name, other.priority);
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isDone() {
        return done;
    }

    public boolean setDone(boolean done) {
        this.done = done;
        return done;
    }

    public TaskSummary toSummary(){
        return new TaskSummary(this.id, this.name, this.done, this.priority);
    }

    public static int getTotalCreated(){
        return count;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return id == task.id && done == task.done && Objects.equals(name, task.name) && priority == task.priority;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, done, priority);
    }

    public String getInfo(){
        if(!done)
            return " [] " + id  + " " + name + " " + priority;
        else
            return " [X] " + id + " " + name + " " + priority;
    }

    @Override
    public String toString() {
        return "com.myproject.Task{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", done=" + done +
                '}';
    }
}
