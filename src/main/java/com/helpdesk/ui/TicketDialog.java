package com.helpdesk.ui;

import com.helpdesk.dao.TicketDAO;
import com.helpdesk.model.Ticket;
import com.helpdesk.model.User;

import javax.swing.*;
import java.awt.*;

public class TicketDialog extends JDialog {

    private Ticket ticket;
    private User currentUser;
    private TicketDAO ticketDAO;

    private JTextField titleField;
    private JTextArea descArea;
    private JComboBox<String> priorityBox;
    private JComboBox<String> statusBox;

    public TicketDialog(JFrame parent, User currentUser, Ticket ticket) {
        super(parent, ticket == null ? "Create New Ticket" : "Edit Ticket", true);
        this.currentUser = currentUser;
        this.ticket = ticket;
        this.ticketDAO = new TicketDAO();

        setSize(400, 400);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        titleField = new JTextField(20);
        formPanel.add(titleField, gbc);

        // Priority
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Priority:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        priorityBox = new JComboBox<>(new String[]{"LOW", "MEDIUM", "HIGH"});
        formPanel.add(priorityBox, gbc);

        // Status (only meaningful for edit, but let's show it)
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        statusBox = new JComboBox<>(new String[]{"OPEN", "IN_PROGRESS", "RESOLVED"});
        if (ticket == null || "USER".equals(currentUser.getRole())) {
            // Users shouldn't typically change status arbitrarily, or maybe they can close it. 
            // For simplicity, disable status box if creating new ticket.
            statusBox.setEnabled(false);
        }
        formPanel.add(statusBox, gbc);

        // Description
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        descArea = new JTextArea(5, 20);
        descArea.setLineWrap(true);
        formPanel.add(new JScrollPane(descArea), gbc);

        // Populate fields if edit
        if (ticket != null) {
            titleField.setText(ticket.getTitle());
            titleField.setEditable(false); // don't change title after creation
            descArea.setText(ticket.getDescription());
            descArea.setEditable(false);
            priorityBox.setSelectedItem(ticket.getPriority());
            priorityBox.setEnabled(false); // Only status changes generally permitted
            statusBox.setSelectedItem(ticket.getStatus());
            
            if ("ADMIN".equals(currentUser.getRole()) || "AGENT".equals(currentUser.getRole())) {
                statusBox.setEnabled(true);
            }
        }

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> saveTicket());
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        // Extra option for Assigning to Self (for agents/admins)
        if (ticket != null && ("ADMIN".equals(currentUser.getRole()) || "AGENT".equals(currentUser.getRole()))) {
            JButton assignButton = new JButton("Claim Ticket");
            assignButton.addActionListener(e -> {
                ticketDAO.assignTicket(ticket.getId(), currentUser.getId());
                JOptionPane.showMessageDialog(this, "Ticket claimed successfully!");
                dispose();
            });
            buttonPanel.add(assignButton);
        }

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void saveTicket() {
        if (ticket == null) {
            // Create
            String title = titleField.getText();
            String desc = descArea.getText();
            String prio = (String) priorityBox.getSelectedItem();

            if (title.isEmpty() || desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title and description required.");
                return;
            }

            Ticket newTicket = new Ticket();
            newTicket.setTitle(title);
            newTicket.setDescription(desc);
            newTicket.setPriority(prio);
            newTicket.setCreatedBy(currentUser.getId());
            newTicket.setAssignedTo(0); // Unassigned

            if (ticketDAO.createTicket(newTicket)) {
                JOptionPane.showMessageDialog(this, "Ticket Created.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error creating ticket.");
            }
        } else {
            // Update Status
            String sts = (String) statusBox.getSelectedItem();
            if (ticketDAO.updateTicketStatus(ticket.getId(), sts)) {
                JOptionPane.showMessageDialog(this, "Ticket Updated.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error updating ticket.");
            }
        }
    }
}
