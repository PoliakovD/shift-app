package com.example.shift;

import java.io.Serializable;

public class Task implements Serializable {

    private String title;
    private Priority priority;
    private String comment;
    private Status status = Status.OPEN;

    public Task() {
    }

    public Task(String title, Priority priority, String comment) {
        this.title = title;
        this.priority = priority;
        this.comment = comment;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}