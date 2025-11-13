package model;

public class Personnel {
    private int personnelId;
    private String name;
    private String role;
    private String department;
    private String contactNumber;
    private String email;

    public Personnel() {}

    public Personnel(String name, String role, String department,
                     String contactNumber, String email) {
        this.name = name;
        this.role = role;
        this.department = department;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    // Getters and setters
    public int getPersonnelId() { return personnelId; }
    public void setPersonnelId(int personnelId) { this.personnelId = personnelId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return name + " - " + role + " (" + department + ")";
    }
}