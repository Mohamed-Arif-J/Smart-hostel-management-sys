package model;

public class Complaint {
    private int complaintId;
    private String raisedByRole;
    private int raisedById;
    private String title;
    private String description;
    private String status;
    private String createdAt;

    public Complaint(int complaintId, String raisedByRole, int raisedById, String title,
                     String description, String status, String createdAt) {
        this.complaintId = complaintId;
        this.raisedByRole = raisedByRole;
        this.raisedById = raisedById;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public String getRaisedByRole() {
        return raisedByRole;
    }

    public int getRaisedById() {
        return raisedById;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}