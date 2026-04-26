package com.TaskFlow_1.MyProject;

import java.util.Objects;

public class Task {
    private static final byte EDIT = 1 << 0;
    private static final byte DELETE = 1 << 1;
    private static final byte ASSIGN = 1 << 2;
    private byte permissions = 0;

    private static int count;
    private final int id;
    private String name;
    private boolean done;
    private Priority priority;


    public Task(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Название пустое");
        }
        if(name.length() > AppConfig.MAX_TITLE_LENGTH){
            throw new IllegalArgumentException("Название слишком длинное");
        }

        count++;
        this.id = count;
        this.name = name;
        this.priority = AppConfig.DEFAULT_PRIORITY;
        this.permissions = 0;
    }

    public Task (Task other){
        this(other.name);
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

    public void grantEditPermission() {
        permissions = (byte) (permissions | EDIT);
    }

    public boolean canEdit() {
        return (permissions & EDIT) != 0;
    }

    public void revokeEditPermission() {
        permissions = (byte) (permissions & ~EDIT);
    }

    public void grantDeletePermission() {
        permissions = (byte) (permissions | DELETE);
    }

    public boolean canDelete() {
        return (permissions & DELETE) != 0;
    }

    public void revokeDeletePermission() {
        permissions = (byte) (permissions & ~DELETE);
    }

    public void grantAssignPermission() {
        permissions = (byte) (permissions | ASSIGN);
    }

    public boolean canAssign() {
        return (permissions & ASSIGN) != 0;
    }

    public void revokeAssignPermission() {
        permissions = (byte) (permissions & ~ASSIGN);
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
