package com.campus.client.ui;

public class LeaveApplication {
    private String id;
    private String dateRange;
    private String leaveType;
    private String status;
    private String reason;
    private String attachment;

    public LeaveApplication(String id, String dateRange, String leaveType, String status, String reason, String attachment) {
        this.id = id;
        this.dateRange = dateRange;
        this.leaveType = leaveType;
        this.status = status;
        this.reason = reason;
        this.attachment = attachment;
    }

    // Getters needed by JavaFX TableView to read row values
    public String getId() { return id; }
    public String getDateRange() { return dateRange; }
    public String getLeaveType() { return leaveType; }
    public String getStatus() { return status; }
    public String getReason() { return reason; }
    public String getAttachment() { return attachment; }
    // Setter 🌟
    public void setStatus(String status) {
        this.status = status;
    }
}
