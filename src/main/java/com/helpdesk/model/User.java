package com.helpdesk.model;

public class User {
    private int id;
    private String username;
    private String password;
    private String role; // "ADMIN" or "USER" or "AGENT"

    public User() {}

    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    // In a real app we'd hash passwords
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
