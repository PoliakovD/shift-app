package com.example.shift;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.util.concurrent.atomic.AtomicInteger;

@Named("stats")
@ApplicationScoped
public class StatsBean {
    private final AtomicInteger created = new AtomicInteger();

    public void increment() {
        created.incrementAndGet();
    }

    public int getCreated() {
        return created.get();
    }
}