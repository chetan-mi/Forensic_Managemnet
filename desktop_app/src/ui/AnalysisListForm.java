package ui;

import model.LabAnalysis;
import service.LabAnalysisService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class AnalysisListForm extends JFrame {
    private JTable analysisTable;
    private LabAnalysisService labAnalysisService;
    private MainWindow mainWindow;

    public AnalysisListForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.labAnalysisService = new LabAnalysisService();

        setTitle("Lab Analysis List");
        setSize(800, 600);
        setLocationRelativeTo(mainWindow);

        initComponents();
        loadAnalysis();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Table
        analysisTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(analysisTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
        JButton viewButton = new JButton("View Details");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton closeButton = new JButton("Close");

        refreshButton.addActionListener(e -> loadAnalysis());
        viewButton.addActionListener(this::viewAnalysisDetails);
        editButton.addActionListener(this::editAnalysis);
        deleteButton.addActionListener(this::deleteAnalysis);
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(refreshButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadAnalysis() {
        List<LabAnalysis> analysisList = labAnalysisService.getAllLabAnalysis();

        String[] columnNames = {"Analysis ID", "Evidence ID", "Analyst ID", "Type", "Start Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (LabAnalysis analysis : analysisList) {
            Object[] row = {
                    analysis.getAnalysisId(),
                    analysis.getEvidenceId(),
                    analysis.getAnalystId(),
                    analysis.getAnalysisType(),
                    analysis.getStartDate(),
                    analysis.getStatus()
            };
            model.addRow(row);
        }

        analysisTable.setModel(model);
    }

    private void viewAnalysisDetails(ActionEvent e) {
        int selectedRow = analysisTable.getSelectedRow();
        if (selectedRow >= 0) {
            int analysisId = (int) analysisTable.getValueAt(selectedRow, 0);
            LabAnalysis analysis = labAnalysisService.getLabAnalysisById(analysisId);

            if (analysis != null) {
                StringBuilder details = new StringBuilder();
                details.append("Analysis ID: ").append(analysis.getAnalysisId()).append("\n");
                details.append("Evidence ID: ").append(analysis.getEvidenceId()).append("\n");
                details.append("Analyst ID: ").append(analysis.getAnalystId()).append("\n");
                details.append("Type: ").append(analysis.getAnalysisType()).append("\n");
                details.append("Start Date: ").append(analysis.getStartDate()).append("\n");
                details.append("Completion Date: ").append(analysis.getCompletionDate()).append("\n");
                details.append("Results: ").append(analysis.getResults()).append("\n");
                details.append("Status: ").append(analysis.getStatus());

                JOptionPane.showMessageDialog(this, details.toString(), "Analysis Details", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an analysis first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void editAnalysis(ActionEvent e) {
        int selectedRow = analysisTable.getSelectedRow();
        if (selectedRow >= 0) {
            int analysisId = (int) analysisTable.getValueAt(selectedRow, 0);
            LabAnalysis analysis = labAnalysisService.getLabAnalysisById(analysisId);

            if (analysis != null) {
                EditAnalysisForm editForm = new EditAnalysisForm(mainWindow, analysis);
                editForm.setVisible(true);
                dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an analysis first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteAnalysis(ActionEvent e) {
        int selectedRow = analysisTable.getSelectedRow();
        if (selectedRow >= 0) {
            int analysisId = (int) analysisTable.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this analysis?","Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (labAnalysisService.deleteLabAnalysis(analysisId)) {
                    JOptionPane.showMessageDialog(this, "Analysis deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadAnalysis();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete analysis", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an analysis first", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
}