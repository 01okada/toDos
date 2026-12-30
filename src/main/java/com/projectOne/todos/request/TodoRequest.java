package com.projectOne.todos.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class TodoRequest {


    @NotEmpty(message = "Title is mandatory ")
    @Size(min= 3, max= 30, message = "Title mus be at least 3 characters long")
    private String title;

    @NotEmpty(message = "description is mandatory ")
    @Size(min= 3, max= 255, message = "description mus be at least 3 characters long")
    private String description;

    @Min(1)
    @Max(100)
    private int priority;

    public TodoRequest(String title, String description, int priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }
}
