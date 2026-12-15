package com.example.shift;

public enum TaskFilter {
    ALL("Все"),
    OPEN("Только открытые"),
    DONE("Выполненные");

    private final String label;

    TaskFilter(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}