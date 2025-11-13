package ui;

import model.Case;
import service.CaseService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Date;

public class AddCaseForm extends JFrame {
    private JTextField caseNumberField;
    private JTextField caseNameField;
    private JTextArea descriptionArea;
    private JTextField openedDateField;
    private JComboBox<String> statusComboBox;
    private JTextField assignedOfficerField;

    private CaseService caseService;
    private MainWindow mainWindow;

    public AddCaseForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.caseService = new CaseService();

        setTitle("Add New Case");
        setSize(500, 400);
        setLocationRelativeTo(mainWindow);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));

        // Case Number
        formPanel.add(new JLabel("Case Number:"));
        caseNumberField = new JTextField();
        formPanel.add(caseNumberField);

        // Case Name
        formPanel.add(new JLabel("Case Name:"));
        caseNameField = new JTextField();
        formPanel.add(caseNameField);

        // Description
        formPanel.add(new JLabel("Description:"));
        descriptionArea = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        formPanel.add(scrollPane);

        // Opened Date
        formPanel.add(new JLabel("Opened Date (YYYY-MM-DD):"));
        openedDateField = new JTextField();
        formPanel.add(openedDateField);

        // Status
        formPanel.add(new JLabel("Status:"));
        String[] statuses = {"Open", "In Progress", "Closed", "Pending"};
        statusComboBox = new JComboBox<>(statuses);
        formPanel.add(statusComboBox);

        // Assigned Officer
        formPanel.add(new JLabel("Assigned Officer:"));
        assignedOfficerField = new JTextField();
        formPanel.add(assignedOfficerField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(this::saveCase);
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void saveCase(ActionEvent e) {
        try {
            Case forensicCase = new Case();
            forensicCase.setCaseNumber(caseNumberField.getText());
            forensicCase.setCaseName(caseNameField.getText());
            forensicCase.setDescription(descriptionArea.getText());
            forensicCase.setOpenedDate(java.sql.Date.valueOf(openedDateField.getText()));
            forensicCase.setStatus((String) statusComboBox.getSelectedItem());
            forensicCase.setAssignedOfficer(assignedOfficerField.getText());

            if (caseService.addCase(forensicCase)) {
                JOptionPane.showMessageDialog(this, "Case added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add case", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}