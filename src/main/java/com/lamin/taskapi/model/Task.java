package com.lamin.taskapi.model;

import jakarta.persistence.*;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private boolean done;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User owner;

    public Task() {}

    public Task(String title, boolean done, User owner) {
        this.title = title;
        this.done = done;
        this.owner = owner;
    }

    public Long getId() { return id; }

    public String getTitle() { return title; }

    public boolean isDone() { return done; }

    public User getOwner() { return owner; }

    public void setTitle(String title) { this.title = title; }

    public void setDone(boolean done) { this.done = done; }

    public void setOwner(User owner) { this.owner = owner; }
}