package com.helpdesk.ui;

import com.helpdesk.model.User;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private User currentUser;

    public MainFrame() {
        setTitle("Helpdesk System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add Login Panel
        LoginPanel loginPanel = new LoginPanel(this);
        mainPanel.add(loginPanel, "LOGIN");

        add(mainPanel);
    }

    public void loginSuccess(User user) {
        this.currentUser = user;
        
        // When login is successful, add the dashboard and switch to it
        DashboardPanel dashboardPanel = new DashboardPanel(this, currentUser);
        mainPanel.add(dashboardPanel, "DASHBOARD");
        
        cardLayout.show(mainPanel, "DASHBOARD");
        setTitle("Helpdesk System - Logged in as: " + user.getUsername() + " (" + user.getRole() + ")");
    }

    public void logout() {
        this.currentUser = null;
        cardLayout.show(mainPanel, "LOGIN");
        setTitle("Helpdesk System");
    }
}
