package com.example.shift;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("taskForm")
@RequestScoped
public class TaskFormBean implements Serializable {


    private String title;
    private Priority priority = Priority.MEDIUM;
    private String comment;

    @Inject
    private SessionBean sessionBean;

    @Inject
    private StatsBean stats;

    public String add() {
        Task task = new Task(title.trim(), priority, comment);
        sessionBean.addTask(task);
        stats.increment();
        title = "";
        comment = "";
        priority = Priority.MEDIUM;
        return "tasks?faces-redirect=true";
    }

    public Priority[] getPriorities() {
        return Priority.values();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}