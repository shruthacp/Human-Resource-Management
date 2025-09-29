package net.javaguides.hrms.bean;

public class Leave {
    private String leaveCode;
    private String leaveType;
    private String description;
    private int noOfDays;

    // Default Constructor
    public Leave() {}

    // Parameterized Constructor
    public Leave(String leaveCode, String leaveType, String description, int noOfDays) {
        this.leaveCode = leaveCode;
        this.leaveType = leaveType;
        this.description = description;
        this.noOfDays = noOfDays;
    }

    // Getters and Setters
    public String getLeaveCode() {
        return leaveCode;
    }

    public void setLeaveCode(String leaveCode) {
        this.leaveCode = leaveCode;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getNoOfDays() {
        return noOfDays;
    }

    public void setNoOfDays(int noOfDays) {
        this.noOfDays = noOfDays;
    }

    // Optional: toString() for debugging
    @Override
    public String toString() {
        return "Leave{" +
                "leaveCode='" + leaveCode + '\'' +
                ", leaveType='" + leaveType + '\'' +
                ", description='" + description + '\'' +
                ", noOfDays=" + noOfDays +
                '}';
    }
}
