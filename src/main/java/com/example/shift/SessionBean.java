package com.example.shift;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Named("sessionBean")
@SessionScoped
public class SessionBean implements Serializable {

    private String userName;
    private String shift = "DAY";
    private final List<Task> tasks = new ArrayList<>();
    private TaskFilter filter = TaskFilter.ALL;

    private LocalDateTime loginTime;

    public String login() {
        if (userName == null || userName.trim().length() < 2) {
            return null;
        }
        userName = userName.trim();
        loginTime = LocalDateTime.now();
        return "tasks?faces-redirect=true";
    }

    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    public String getLoginTimeFormatted() {
        if (loginTime == null) {
            return "";
        }
        return loginTime.format(DateTimeFormatter.ofPattern("HH:mm dd/MM/yy"));
    }

    public String logout() {
        FacesContext.getCurrentInstance()
                .getExternalContext()
                .invalidateSession();
        return "login?faces-redirect=true";
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void toggle(Task task) {
        task.setStatus(task.getStatus() == Status.OPEN ? Status.DONE : Status.OPEN);
    }

    public void delete(Task task) {
        tasks.remove(task);
    }

    public List<Task> getFilteredTasks() {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            boolean match;
            if (filter == TaskFilter.ALL) {
                match = true;
            } else if (filter == TaskFilter.OPEN) {
                match = t.getStatus() == Status.OPEN;
            } else {
                match = t.getStatus() == Status.DONE;
            }
            if (match) {
                result.add(t);
            }
        }
        return result;
    }

    public TaskFilter[] getFilters() {
        return TaskFilter.values();
    }

    public boolean isLoggedIn() {
        return userName != null && !userName.isBlank();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public TaskFilter getFilter() {
        return filter;
    }

    public void setFilter(TaskFilter filter) {
        this.filter = filter;
    }
}