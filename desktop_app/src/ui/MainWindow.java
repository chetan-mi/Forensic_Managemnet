package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainWindow extends JFrame {
    public MainWindow() {
        setTitle("Forensic Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();

        // Case Management Menu
        JMenu caseMenu = new JMenu("Case Management");
        JMenuItem addCaseItem = new JMenuItem("Add New Case");
        JMenuItem viewCasesItem = new JMenuItem("View Cases");

        caseMenu.add(addCaseItem);
        caseMenu.add(viewCasesItem);

        // Evidence Menu
        JMenu evidenceMenu = new JMenu("Evidence Management");
        JMenuItem addEvidenceItem = new JMenuItem("Add Evidence");
        JMenuItem viewEvidenceItem = new JMenuItem("View Evidence");

        evidenceMenu.add(addEvidenceItem);
        evidenceMenu.add(viewEvidenceItem);

        // Personnel Menu
        JMenu personnelMenu = new JMenu("Personnel");
        JMenuItem viewPersonnelItem = new JMenuItem("View Personnel");
        JMenuItem addPersonnelItem = new JMenuItem("Add Personnel");

        personnelMenu.add(viewPersonnelItem);
        personnelMenu.add(addPersonnelItem);

        // Analysis Menu
        JMenu analysisMenu = new JMenu("Lab Analysis");
        JMenuItem addAnalysisItem = new JMenuItem("Add Analysis");
        JMenuItem viewAnalysisItem = new JMenuItem("View Analysis");

        analysisMenu.add(addAnalysisItem);
        analysisMenu.add(viewAnalysisItem);

        menuBar.add(caseMenu);
        menuBar.add(evidenceMenu);
        menuBar.add(personnelMenu);
        menuBar.add(analysisMenu);

        setJMenuBar(menuBar);

        // Add action listeners
        addCaseItem.addActionListener(e -> showAddCaseForm());
        viewCasesItem.addActionListener(e -> showCasesList());
        viewPersonnelItem.addActionListener(e -> showPersonnelList());
        addPersonnelItem.addActionListener(e -> showAddPersonnelForm());
        addEvidenceItem.addActionListener(e -> showAddEvidenceForm());
        viewEvidenceItem.addActionListener(e -> showEvidenceList());
        addAnalysisItem.addActionListener(e -> showAddAnalysisForm());
        viewAnalysisItem.addActionListener(e -> showAnalysisList());

        // Add status bar
        JPanel statusPanel = new JPanel();
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        statusPanel.setPreferredSize(new Dimension(getWidth(), 20));
        statusPanel.setLayout(new BoxLayout(statusPanel, BoxLayout.X_AXIS));
        JLabel statusLabel = new JLabel("Ready");
        statusPanel.add(statusLabel);
        add(statusPanel, BorderLayout.SOUTH);

        // Add welcome panel
        JPanel welcomePanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Forensic Management System", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomePanel.add(welcomeLabel, BorderLayout.CENTER);
        add(welcomePanel, BorderLayout.CENTER);
    }

    private void showAddCaseForm() {
        AddCaseForm addCaseForm = new AddCaseForm(this);
        addCaseForm.setVisible(true);
    }

    private void showCasesList() {
        CaseListForm caseListForm = new CaseListForm(this);
        caseListForm.setVisible(true);
    }

    private void showPersonnelList() {
        PersonnelListForm personnelListForm = new PersonnelListForm(this);
        personnelListForm.setVisible(true);
    }

    private void showAddPersonnelForm() {
        AddPersonnelForm addPersonnelForm = new AddPersonnelForm(this);
        addPersonnelForm.setVisible(true);
    }

    private void showAddEvidenceForm() {
        AddEvidenceForm addEvidenceForm = new AddEvidenceForm(this);
        addEvidenceForm.setVisible(true);
    }

    private void showEvidenceList() {
        EvidenceListForm evidenceListForm = new EvidenceListForm(this);
        evidenceListForm.setVisible(true);
    }

    private void showAddAnalysisForm() {
        AddAnalysisForm addAnalysisForm = new AddAnalysisForm(this);
        addAnalysisForm.setVisible(true);
    }

    private void showAnalysisList() {
        AnalysisListForm analysisListForm = new AnalysisListForm(this);
        analysisListForm.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            MainWindow mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        });
    }
}