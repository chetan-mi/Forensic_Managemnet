package ui;

import model.Evidence;
import service.EvidenceService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class EvidenceListForm extends JFrame {
    private JTable evidenceTable;
    private EvidenceService evidenceService;
    private MainWindow mainWindow;

    public EvidenceListForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.evidenceService = new EvidenceService();

        setTitle("Evidence List");
        setSize(800, 600);
        setLocationRelativeTo(mainWindow);

        initComponents();
        loadEvidence();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Table
        evidenceTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(evidenceTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
        JButton viewButton = new JButton("View Details");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton closeButton = new JButton("Close");

        refreshButton.addActionListener(e -> loadEvidence());
        viewButton.addActionListener(this::viewEvidenceDetails);
        editButton.addActionListener(this::editEvidence);
        deleteButton.addActionListener(this::deleteEvidence);
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(refreshButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadEvidence() {
        List<Evidence> evidenceList = evidenceService.getAllEvidence();

        String[] columnNames = {"Evidence ID", "Case ID", "Item Name", "Collection Date", "Location", "Status"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Evidence evidence : evidenceList) {
            Object[] row = {
                    evidence.getEvidenceId(),
                    evidence.getCaseId(),
                    evidence.getItemName(),
                    evidence.getCollectionDate(),
                    evidence.getLocationFound(),
                    evidence.getStatus()
            };
            model.addRow(row);
        }

        evidenceTable.setModel(model);
    }

    private void viewEvidenceDetails(ActionEvent e) {
        int selectedRow = evidenceTable.getSelectedRow();
        if (selectedRow >= 0) {
            int evidenceId = (int) evidenceTable.getValueAt(selectedRow, 0);
            Evidence evidence = evidenceService.getEvidenceById(evidenceId);

            if (evidence != null) {
                StringBuilder details = new StringBuilder();
                details.append("Item Name: ").append(evidence.getItemName()).append("\n");
                details.append("Case ID: ").append(evidence.getCaseId()).append("\n");
                details.append("Description: ").append(evidence.getDescription()).append("\n");
                details.append("Collection Date: ").append(evidence.getCollectionDate()).append("\n");
                details.append("Location Found: ").append(evidence.getLocationFound()).append("\n");
                details.append("Storage Location: ").append(evidence.getStorageLocation()).append("\n");
                details.append("Status: ").append(evidence.getStatus());

                JOptionPane.showMessageDialog(this, details.toString(), "Evidence Details", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an evidence item first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void editEvidence(ActionEvent e) {
        int selectedRow = evidenceTable.getSelectedRow();
        if (selectedRow >= 0) {
            int evidenceId = (int) evidenceTable.getValueAt(selectedRow, 0);
            Evidence evidence = evidenceService.getEvidenceById(evidenceId);

            if (evidence != null) {
                EditEvidenceForm editForm = new EditEvidenceForm(mainWindow, evidence);
                editForm.setVisible(true);
                dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an evidence item first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteEvidence(ActionEvent e) {
        int selectedRow = evidenceTable.getSelectedRow();
        if (selectedRow >= 0) {
            int evidenceId = (int) evidenceTable.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this evidence?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (evidenceService.deleteEvidence(evidenceId)) {
                    JOptionPane.showMessageDialog(this, "Evidence deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadEvidence();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete evidence", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an evidence item first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
}