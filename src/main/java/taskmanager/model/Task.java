package taskmanager.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Task {

    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private LocalDate deadline;
    private List<Tag> tags;

    public Task(String title, String description, Priority priority, Status status, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.deadline = deadline;
        this.tags = new ArrayList<>();
    }

    // --- Getters ---

    public String getTitle()            { return title; }
    public String getDescription()      { return description; }
    public Priority getPriority()       { return priority; }
    public Status getStatus()           { return status; }
    public LocalDate getDeadline()      { return deadline; }
    public List<Tag> getTags()          { return tags; }

    // --- Setters ---

    public void setTitle(String title)              { this.title = title; }
    public void setDescription(String description)  { this.description = description; }
    public void setPriority(Priority priority)      { this.priority = priority; }
    public void setStatus(Status status)            { this.status = status; }
    public void setDeadline(LocalDate deadline)     { this.deadline = deadline; }

    // --- Helpers ---

    public void addTag(Tag tag) {
        tags.add(tag);
    }

    public boolean isCompleted() {
        return this.status == Status.COMPLETED;
    }

    public boolean isOverdue() {
        return deadline != null && deadline.isBefore(LocalDate.now()) && !isCompleted();
    }

    @Override
    public String toString() {
        return title;
    }
}
