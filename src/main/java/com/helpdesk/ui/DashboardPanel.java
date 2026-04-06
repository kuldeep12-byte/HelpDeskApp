package com.helpdesk.ui;

import com.helpdesk.dao.TicketDAO;
import com.helpdesk.model.Ticket;
import com.helpdesk.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DashboardPanel extends JPanel {

    private MainFrame mainFrame;
    private User currentUser;
    private TicketDAO ticketDAO;
    private JTable ticketTable;
    private DefaultTableModel tableModel;

    public DashboardPanel(MainFrame mainFrame, User currentUser) {
        this.mainFrame = mainFrame;
        this.currentUser = currentUser;
        this.ticketDAO = new TicketDAO();

        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.add(welcomeLabel, BorderLayout.WEST);

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> mainFrame.logout());
        headerPanel.add(logoutButton, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // Ticket Table
        String[] columns = {"ID", "Title", "Status", "Priority", "Assigned To"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        ticketTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(ticketTable);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Actions Panel
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        actionsPanel.add(refreshButton);

        JButton newTicketButton = new JButton("New Ticket");
        newTicketButton.addActionListener(e -> {
            TicketDialog dialog = new TicketDialog(mainFrame, currentUser, null);
            dialog.setVisible(true);
            refreshTable();
        });
        actionsPanel.add(newTicketButton);
        
        JButton viewEditButton = new JButton("View / Edit Ticket");
        viewEditButton.addActionListener(e -> {
            int selectedRow = ticketTable.getSelectedRow();
            if (selectedRow >= 0) {
                int ticketId = (int) tableModel.getValueAt(selectedRow, 0);
                // Getting full ticket from DB
                Ticket selectedTicket = getTicketById(ticketId);
                if (selectedTicket != null) {
                    TicketDialog dialog = new TicketDialog(mainFrame, currentUser, selectedTicket);
                    dialog.setVisible(true);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a ticket first.");
            }
        });
        actionsPanel.add(viewEditButton);

        add(actionsPanel, BorderLayout.SOUTH);

        // Load data initially
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0); // clear existing
        List<Ticket> tickets;
        
        // Admins and Agents see all tickets, regular users see only theirs
        if ("ADMIN".equals(currentUser.getRole()) || "AGENT".equals(currentUser.getRole())) {
            tickets = ticketDAO.getAllTickets();
        } else {
            tickets = ticketDAO.getTicketsByUserId(currentUser.getId());
        }

        for (Ticket t : tickets) {
            tableModel.addRow(new Object[]{
                t.getId(),
                t.getTitle(),
                t.getStatus(),
                t.getPriority(),
                t.getAssignedTo() == 0 ? "Unassigned" : "Agent ID: " + t.getAssignedTo()
            });
        }
    }
    
    // Helper to get ticket by ID from the current list or DB
    private Ticket getTicketById(int id) {
        List<Ticket> tickets = ticketDAO.getAllTickets();
        for(Ticket t : tickets) {
            if(t.getId() == id) return t;
        }
        return null;
    }
}
