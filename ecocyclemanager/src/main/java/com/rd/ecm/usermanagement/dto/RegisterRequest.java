package com.rd.ecm.usermanagement.dto;

public class RegisterRequest {
    private String fullName;
    private String phoneNumber;
    private String password;

    // getters / setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
