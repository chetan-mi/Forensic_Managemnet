package ui;

import model.Case;
import model.Evidence;
import service.CaseService;
import service.EvidenceService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class EditEvidenceForm extends JFrame {
    private JComboBox<Case> caseComboBox;
    private JTextField itemNameField;
    private JTextArea descriptionArea;
    private JTextField collectionDateField;
    private JTextField locationFoundField;
    private JTextField storageLocationField;
    private JComboBox<String> statusComboBox;

    private EvidenceService evidenceService;
    private CaseService caseService;
    private MainWindow mainWindow;
    private Evidence evidence;

    public EditEvidenceForm(MainWindow mainWindow, Evidence evidence) {
        this.mainWindow = mainWindow;
        this.evidence = evidence;
        this.evidenceService = new EvidenceService();
        this.caseService = new CaseService();

        setTitle("Edit Evidence");
        setSize(500, 400);
        setLocationRelativeTo(mainWindow);

        initComponents();
        populateFields();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));

        // Case
        formPanel.add(new JLabel("Case:"));
        List<Case> cases = caseService.getAllCases();
        caseComboBox = new JComboBox<>(cases.toArray(new Case[0]));
        caseComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Case) {
                    Case forensicCase = (Case) value;
                    setText(forensicCase.getCaseNumber() + " - " + forensicCase.getCaseName());
                }
                return this;
            }
        });
        formPanel.add(caseComboBox);

        // Item Name
        formPanel.add(new JLabel("Item Name:"));
        itemNameField = new JTextField();
        formPanel.add(itemNameField);

        // Description
        formPanel.add(new JLabel("Description:"));
        descriptionArea = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        formPanel.add(scrollPane);

        // Collection Date
        formPanel.add(new JLabel("Collection Date (YYYY-MM-DD):"));
        collectionDateField = new JTextField();
        formPanel.add(collectionDateField);

        // Location Found
        formPanel.add(new JLabel("Location Found:"));
        locationFoundField = new JTextField();
        formPanel.add(locationFoundField);

        // Storage Location
        formPanel.add(new JLabel("Storage Location:"));
        storageLocationField = new JTextField();
        formPanel.add(storageLocationField);

        // Status
        formPanel.add(new JLabel("Status:"));
        String[] statuses = {"Collected", "In Storage", "Analyzed", "Disposed"};
        statusComboBox = new JComboBox<>(statuses);
        formPanel.add(statusComboBox);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(this::saveEvidence);
        cancelButton.addActionListener(e -> {
            new EvidenceListForm(mainWindow).setVisible(true);
            dispose();
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void populateFields() {
        // Set the case in the combo box
        List<Case> cases = caseService.getAllCases();
        for (Case forensicCase : cases) {
            if (forensicCase.getCaseId() == evidence.getCaseId()) {
                caseComboBox.setSelectedItem(forensicCase);
                break;
            }
        }

        itemNameField.setText(evidence.getItemName());
        descriptionArea.setText(evidence.getDescription());
        collectionDateField.setText(evidence.getCollectionDate().toString());
        locationFoundField.setText(evidence.getLocationFound());
        storageLocationField.setText(evidence.getStorageLocation());
        statusComboBox.setSelectedItem(evidence.getStatus());
    }

    private void saveEvidence(ActionEvent e) {
        try {
            Case selectedCase = (Case) caseComboBox.getSelectedItem();
            evidence.setCaseId(selectedCase.getCaseId());
            evidence.setItemName(itemNameField.getText());
            evidence.setDescription(descriptionArea.getText());
            evidence.setCollectionDate(java.sql.Date.valueOf(collectionDateField.getText()));
            evidence.setLocationFound(locationFoundField.getText());
            evidence.setStorageLocation(storageLocationField.getText());
            evidence.setStatus((String) statusComboBox.getSelectedItem());

            if (evidenceService.updateEvidence(evidence)) {
                JOptionPane.showMessageDialog(this, "Evidence updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                new EvidenceListForm(mainWindow).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update evidence", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}