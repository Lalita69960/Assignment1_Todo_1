package se.Lexicon.model;

import java.time.LocalDate;

public class TodoItem {
    private int id;
    private String title;
    private String taskDescription;
    private LocalDate deadLine;
    private boolean done;
    private Person creator;

    public TodoItem(int id, String title, String taskDescription, LocalDate deadLine, Person creator) {
        if (title == null || title.isEmpty() || deadLine == null || creator == null) {
            throw new IllegalArgumentException("Invalid input.");
        }
        this.id = id;
        this.title = title;
        this.taskDescription = taskDescription;
        this.deadLine = deadLine;
        this.creator = creator;
        this.done = false;
    }

    public int getId() { return id; }

    public String getTitle() { return title; }

    public void setTitle(String title) {
        if (title == null || title.isEmpty()) throw new IllegalArgumentException("Title is required.");
        this.title = title;
    }

    public String getTaskDescription() { return taskDescription; }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDate getDeadLine() { return deadLine; }

    public void setDeadLine(LocalDate deadLine) {
        if (deadLine == null) throw new IllegalArgumentException("Deadline is required.");
        this.deadLine = deadLine;
    }

    public boolean isDone() { return done; }

    public void setDone(boolean done) {
        this.done = done;
    }

    public Person getCreator() { return creator; }

    public void setCreator(Person creator) {
        if (creator == null) throw new IllegalArgumentException("Creator is required.");
        this.creator = creator;
    }

    public boolean isOverdue() {
        return !done && LocalDate.now().isAfter(deadLine);
    }

    public String getSummary() {
        return "id: " + id + ", title: " + title + ", description: " + taskDescription + ", deadline: " +
                deadLine + ", done: " + done + ", creator: [" + creator.getSummary() + "]";
    }








}
