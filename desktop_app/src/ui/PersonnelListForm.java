package ui;

import model.Personnel;
import service.PersonnelService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class PersonnelListForm extends JFrame {
    private JTable personnelTable;
    private PersonnelService personnelService;
    private MainWindow mainWindow;

    public PersonnelListForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.personnelService = new PersonnelService();

        setTitle("Personnel List");
        setSize(800, 600);
        setLocationRelativeTo(mainWindow);

        initComponents();
        loadPersonnel();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Table
        personnelTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(personnelTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
        JButton viewButton = new JButton("View Details");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton closeButton = new JButton("Close");

        refreshButton.addActionListener(e -> loadPersonnel());
        viewButton.addActionListener(this::viewPersonnelDetails);
        editButton.addActionListener(this::editPersonnel);
        deleteButton.addActionListener(this::deletePersonnel);
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(refreshButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadPersonnel() {
        List<Personnel> personnelList = personnelService.getAllPersonnel();

        String[] columnNames = {"ID", "Name", "Role", "Department", "Contact", "Email"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Personnel personnel : personnelList) {
            Object[] row = {
                    personnel.getPersonnelId(),
                    personnel.getName(),
                    personnel.getRole(),
                    personnel.getDepartment(),
                    personnel.getContactNumber(),
                    personnel.getEmail()
            };
            model.addRow(row);
        }

        personnelTable.setModel(model);
    }

    private void viewPersonnelDetails(ActionEvent e) {
        int selectedRow = personnelTable.getSelectedRow();
        if (selectedRow >= 0) {
            int personnelId = (int) personnelTable.getValueAt(selectedRow, 0);
            Personnel personnel = personnelService.getPersonnelById(personnelId);

            if (personnel != null) {
                StringBuilder details = new StringBuilder();
                details.append("Name: ").append(personnel.getName()).append("\n");
                details.append("Role: ").append(personnel.getRole()).append("\n");
                details.append("Department: ").append(personnel.getDepartment()).append("\n");
                details.append("Contact: ").append(personnel.getContactNumber()).append("\n");
                details.append("Email: ").append(personnel.getEmail());

                JOptionPane.showMessageDialog(this, details.toString(), "Personnel Details", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a personnel first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void editPersonnel(ActionEvent e) {
        int selectedRow = personnelTable.getSelectedRow();
        if (selectedRow >= 0) {
            int personnelId = (int) personnelTable.getValueAt(selectedRow, 0);
            Personnel personnel = personnelService.getPersonnelById(personnelId);

            if (personnel != null) {
                EditPersonnelForm editForm = new EditPersonnelForm(mainWindow, personnel);
                editForm.setVisible(true);
                dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a personnel first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deletePersonnel(ActionEvent e) {
        int selectedRow = personnelTable.getSelectedRow();
        if (selectedRow >= 0) {
            int personnelId = (int) personnelTable.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this personnel?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (personnelService.deletePersonnel(personnelId)) {
                    JOptionPane.showMessageDialog(this, "Personnel deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadPersonnel();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete personnel", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a personnel first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
}