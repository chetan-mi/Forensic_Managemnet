package ui;

import model.Evidence;
import model.LabAnalysis;
import model.Personnel;
import service.EvidenceService;
import service.LabAnalysisService;
import service.PersonnelService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Date;
import java.util.List;

public class AddAnalysisForm extends JFrame {
    private JComboBox<Evidence> evidenceComboBox;
    private JComboBox<Personnel> analystComboBox;
    private JTextField analysisTypeField;
    private JTextField startDateField;
    private JTextField completionDateField;
    private JTextArea resultsArea;
    private JComboBox<String> statusComboBox;

    private LabAnalysisService labAnalysisService;
    private EvidenceService evidenceService;
    private PersonnelService personnelService;
    private MainWindow mainWindow;

    public AddAnalysisForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.labAnalysisService = new LabAnalysisService();
        this.evidenceService = new EvidenceService();
        this.personnelService = new PersonnelService();

        setTitle("Add Lab Analysis");
        setSize(600, 500);
        setLocationRelativeTo(mainWindow);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));

        // Evidence
        formPanel.add(new JLabel("Evidence:"));
        List<Evidence> evidenceList = evidenceService.getAllEvidence();
        evidenceComboBox = new JComboBox<>(evidenceList.toArray(new Evidence[0]));
        evidenceComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Evidence) {
                    Evidence evidence = (Evidence) value;
                    setText(evidence.getItemName() + " (Case ID: " + evidence.getCaseId() + ")");
                }
                return this;
            }
        });
        formPanel.add(evidenceComboBox);

        // Analyst
        formPanel.add(new JLabel("Analyst:"));
        List<Personnel> analysts = personnelService.getAllPersonnel();
        analystComboBox = new JComboBox<>(analysts.toArray(new Personnel[0]));
        analystComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Personnel) {
                    Personnel personnel = (Personnel) value;
                    setText(personnel.getName() + " (" + personnel.getRole() + ")");
                }
                return this;
            }
        });
        formPanel.add(analystComboBox);

        // Analysis Type
        formPanel.add(new JLabel("Analysis Type:"));
        analysisTypeField = new JTextField();
        formPanel.add(analysisTypeField);

        // Start Date
        formPanel.add(new JLabel("Start Date (YYYY-MM-DD):"));
        startDateField = new JTextField();
        formPanel.add(startDateField);

        // Completion Date
        formPanel.add(new JLabel("Completion Date (YYYY-MM-DD):"));
        completionDateField = new JTextField();
        formPanel.add(completionDateField);

        // Results
        formPanel.add(new JLabel("Results:"));
        resultsArea = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        formPanel.add(scrollPane);

        // Status
        formPanel.add(new JLabel("Status:"));
        String[] statuses = {"Pending", "In Progress", "Completed", "Failed"};
        statusComboBox = new JComboBox<>(statuses);
        formPanel.add(statusComboBox);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(this::saveAnalysis);
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void saveAnalysis(ActionEvent e) {
        try {
            LabAnalysis labAnalysis = new LabAnalysis();
            Evidence evidence = (Evidence) evidenceComboBox.getSelectedItem();
            Personnel analyst = (Personnel) analystComboBox.getSelectedItem();

            labAnalysis.setEvidenceId(evidence.getEvidenceId());
            labAnalysis.setAnalystId(analyst.getPersonnelId());
            labAnalysis.setAnalysisType(analysisTypeField.getText());
            labAnalysis.setStartDate(java.sql.Date.valueOf(startDateField.getText()));

            if (!completionDateField.getText().isEmpty()) {
                labAnalysis.setCompletionDate(java.sql.Date.valueOf(completionDateField.getText()));
            }

            labAnalysis.setResults(resultsArea.getText());
            labAnalysis.setStatus((String) statusComboBox.getSelectedItem());

            if (labAnalysisService.addLabAnalysis(labAnalysis)) {
                JOptionPane.showMessageDialog(this, "Analysis added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add analysis", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}