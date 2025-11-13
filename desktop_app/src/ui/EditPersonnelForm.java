package ui;

import model.Personnel;
import service.PersonnelService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class EditPersonnelForm extends JFrame {
    private JTextField nameField;
    private JTextField roleField;
    private JTextField departmentField;
    private JTextField contactNumberField;
    private JTextField emailField;

    private PersonnelService personnelService;
    private MainWindow mainWindow;
    private Personnel personnel;

    public EditPersonnelForm(MainWindow mainWindow, Personnel personnel) {
        this.mainWindow = mainWindow;
        this.personnel = personnel;
        this.personnelService = new PersonnelService();

        setTitle("Edit Personnel");
        setSize(400, 300);
        setLocationRelativeTo(mainWindow);

        initComponents();
        populateFields();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        // Name
        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        // Role
        formPanel.add(new JLabel("Role:"));
        roleField = new JTextField();
        formPanel.add(roleField);

        // Department
        formPanel.add(new JLabel("Department:"));
        departmentField = new JTextField();
        formPanel.add(departmentField);

        // Contact Number
        formPanel.add(new JLabel("Contact Number:"));
        contactNumberField = new JTextField();
        formPanel.add(contactNumberField);

        // Email
        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(this::savePersonnel);
        cancelButton.addActionListener(e -> {
            new PersonnelListForm(mainWindow).setVisible(true);
            dispose();
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void populateFields() {
        nameField.setText(personnel.getName());
        roleField.setText(personnel.getRole());
        departmentField.setText(personnel.getDepartment());
        contactNumberField.setText(personnel.getContactNumber());
        emailField.setText(personnel.getEmail());
    }

    private void savePersonnel(ActionEvent e) {
        try {
            personnel.setName(nameField.getText());
            personnel.setRole(roleField.getText());
            personnel.setDepartment(departmentField.getText());
            personnel.setContactNumber(contactNumberField.getText());
            personnel.setEmail(emailField.getText());

            if (personnelService.updatePersonnel(personnel)) {
                JOptionPane.showMessageDialog(this, "Personnel updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                new PersonnelListForm(mainWindow).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update personnel", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}