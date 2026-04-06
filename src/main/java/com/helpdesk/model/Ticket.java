package com.helpdesk.model;

import java.util.Date;

public class Ticket {
    private int id;
    private String title;
    private String description;
    private String status; // "OPEN", "IN_PROGRESS", "RESOLVED"
    private String priority; // "LOW", "MEDIUM", "HIGH"
    private int createdBy; // User ID
    private int assignedTo; // User ID (0 if unassigned)
    private Date createdAt;

    public Ticket() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }

    public int getAssignedTo() { return assignedTo; }
    public void setAssignedTo(int assignedTo) { this.assignedTo = assignedTo; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
