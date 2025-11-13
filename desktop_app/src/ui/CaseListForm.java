package ui;

import model.Case;
import service.CaseService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class CaseListForm extends JFrame {
    private JTable casesTable;
    private CaseService caseService;
    private MainWindow mainWindow;

    public CaseListForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.caseService = new CaseService();

        setTitle("Case List");
        setSize(800, 600);
        setLocationRelativeTo(mainWindow);

        initComponents();
        loadCases();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Table
        casesTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(casesTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
        JButton viewButton = new JButton("View Details");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton closeButton = new JButton("Close");

        refreshButton.addActionListener(e -> loadCases());
        viewButton.addActionListener(this::viewCaseDetails);
        editButton.addActionListener(this::editCase);
        deleteButton.addActionListener(this::deleteCase);
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(refreshButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadCases() {
        List<Case> cases = caseService.getAllCases();

        String[] columnNames = {"Case ID", "Case Number", "Case Name", "Opened Date", "Status", "Assigned Officer"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Case forensicCase : cases) {
            Object[] row = {
                    forensicCase.getCaseId(),
                    forensicCase.getCaseNumber(),
                    forensicCase.getCaseName(),
                    forensicCase.getOpenedDate(),
                    forensicCase.getStatus(),
                    forensicCase.getAssignedOfficer()
            };
            model.addRow(row);
        }

        casesTable.setModel(model);
    }

    private void viewCaseDetails(ActionEvent e) {
        int selectedRow = casesTable.getSelectedRow();
        if (selectedRow >= 0) {
            int caseId = (int) casesTable.getValueAt(selectedRow, 0);
            Case forensicCase = caseService.getCaseById(caseId);

            if (forensicCase != null) {
                StringBuilder details = new StringBuilder();
                details.append("Case Number: ").append(forensicCase.getCaseNumber()).append("\n");
                details.append("Case Name: ").append(forensicCase.getCaseName()).append("\n");
                details.append("Description: ").append(forensicCase.getDescription()).append("\n");
                details.append("Opened Date: ").append(forensicCase.getOpenedDate()).append("\n");
                details.append("Status: ").append(forensicCase.getStatus()).append("\n");
                details.append("Assigned Officer: ").append(forensicCase.getAssignedOfficer());

                JOptionPane.showMessageDialog(this, details.toString(), "Case Details", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a case first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void editCase(ActionEvent e) {
        int selectedRow = casesTable.getSelectedRow();
        if (selectedRow >= 0) {
            int caseId = (int) casesTable.getValueAt(selectedRow, 0);
            Case forensicCase = caseService.getCaseById(caseId);

            if (forensicCase != null) {
                EditCaseForm editForm = new EditCaseForm(mainWindow, forensicCase);
                editForm.setVisible(true);
                dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a case first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteCase(ActionEvent e) {
        int selectedRow = casesTable.getSelectedRow();
        if (selectedRow >= 0) {
            int caseId = (int) casesTable.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this case?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (caseService.deleteCase(caseId)) {
                    JOptionPane.showMessageDialog(this, "Case deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadCases();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete case", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a case first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
}