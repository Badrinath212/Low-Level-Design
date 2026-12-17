package com.badri;

public class Admin {
    private String adminId;
    private String adminName;
    private String emailId;
    private String contactNumber;

    public Admin(String adminId, String adminName, String emailId, String contactNumber) {
        this.adminId = adminId;
        this.adminName = adminName;
        this.emailId = emailId;
        this.contactNumber = contactNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public String getAdminId() {
        return adminId;
    }
}
