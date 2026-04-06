package com.helpdesk;

import com.helpdesk.dao.DatabaseHelper;
import com.helpdesk.ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Initialize the database and create tables if they don't exist
        DatabaseHelper.initializeDatabase();

        // Launch the Swing application
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for better UI
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
