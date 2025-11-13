package ui;

import model.Personnel;
import service.PersonnelService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AddPersonnelForm extends JFrame {
    private JTextField nameField;
    private JTextField roleField;
    private JTextField departmentField;
    private JTextField contactNumberField;
    private JTextField emailField;

    private PersonnelService personnelService;
    private MainWindow mainWindow;

    public AddPersonnelForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.personnelService = new PersonnelService();

        setTitle("Add Personnel");
        setSize(400, 300);
        setLocationRelativeTo(mainWindow);

        initComponents();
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
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void savePersonnel(ActionEvent e) {
        try {
            Personnel personnel = new Personnel();
            personnel.setName(nameField.getText());
            personnel.setRole(roleField.getText());
            personnel.setDepartment(departmentField.getText());
            personnel.setContactNumber(contactNumberField.getText());
            personnel.setEmail(emailField.getText());

            if (personnelService.addPersonnel(personnel)) {
                JOptionPane.showMessageDialog(this, "Personnel added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add personnel", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}