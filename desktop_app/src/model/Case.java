package model;

import java.util.Date;

public class Case {
    private int caseId;
    private String caseNumber;
    private String caseName;
    private String description;
    private Date openedDate;
    private String status;
    private String assignedOfficer;

    public Case() {}

    public Case(String caseNumber, String caseName, String description,
                Date openedDate, String status, String assignedOfficer) {
        this.caseNumber = caseNumber;
        this.caseName = caseName;
        this.description = description;
        this.openedDate = openedDate;
        this.status = status;
        this.assignedOfficer = assignedOfficer;
    }

    // Getters and setters
    public int getCaseId() { return caseId; }
    public void setCaseId(int caseId) { this.caseId = caseId; }
    public String getCaseNumber() { return caseNumber; }
    public void setCaseNumber(String caseNumber) { this.caseNumber = caseNumber; }
    public String getCaseName() { return caseName; }
    public void setCaseName(String caseName) { this.caseName = caseName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Date getOpenedDate() { return openedDate; }
    public void setOpenedDate(Date openedDate) { this.openedDate = openedDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAssignedOfficer() { return assignedOfficer; }
    public void setAssignedOfficer(String assignedOfficer) { this.assignedOfficer = assignedOfficer; }

    @Override
    public String toString() {
        return caseNumber + " - " + caseName + " (" + status + ")";
    }
}