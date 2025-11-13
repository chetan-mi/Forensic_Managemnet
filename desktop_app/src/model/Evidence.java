package model;

import java.util.Date;

public class Evidence {
    private int evidenceId;
    private int caseId;
    private String itemName;
    private String description;
    private Date collectionDate;
    private String locationFound;
    private String storageLocation;
    private String status;

    public Evidence() {}

    public Evidence(int caseId, String itemName, String description,
                    Date collectionDate, String locationFound,
                    String storageLocation, String status) {
        this.caseId = caseId;
        this.itemName = itemName;
        this.description = description;
        this.collectionDate = collectionDate;
        this.locationFound = locationFound;
        this.storageLocation = storageLocation;
        this.status = status;
    }

    // Getters and setters
    public int getEvidenceId() { return evidenceId; }
    public void setEvidenceId(int evidenceId) { this.evidenceId = evidenceId; }
    public int getCaseId() { return caseId; }
    public void setCaseId(int caseId) { this.caseId = caseId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Date getCollectionDate() { return collectionDate; }
    public void setCollectionDate(Date collectionDate) { this.collectionDate = collectionDate; }
    public String getLocationFound() { return locationFound; }
    public void setLocationFound(String locationFound) { this.locationFound = locationFound; }
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return itemName + " (" + status + ")";
    }
}