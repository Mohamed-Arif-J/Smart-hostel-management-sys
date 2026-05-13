package dao;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ComplaintDAO {

    public boolean addStudentComplaint(int studentId, String title, String description) {
        String query = "INSERT INTO complaints (raised_by_role, raised_by_id, title, description, status) VALUES ('student', ?, ?, ?, 'Pending')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            pst.setString(2, title);
            pst.setString(3, description);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addMessAdminComplaint(int messAdminUserId, String title, String description) {
        String query = "INSERT INTO complaints (raised_by_role, raised_by_id, title, description, status) VALUES ('mess_admin', ?, ?, ?, 'Pending')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, messAdminUserId);
            pst.setString(2, title);
            pst.setString(3, description);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public java.util.List<model.Complaint> getAllComplaints() {
    java.util.List<model.Complaint> complaints = new java.util.ArrayList<>();

    String query = "SELECT * FROM complaints ORDER BY created_at DESC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query);
         java.sql.ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {
            model.Complaint complaint = new model.Complaint(
                    rs.getInt("complaint_id"),
                    rs.getString("raised_by_role"),
                    rs.getInt("raised_by_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("status"),
                    rs.getString("created_at")
            );
            complaints.add(complaint);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return complaints;
}
public boolean resolveComplaint(int complaintId) {
    String query = "UPDATE complaints SET status = 'Resolved' WHERE complaint_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query)) {

        pst.setInt(1, complaintId);
        int rows = pst.executeUpdate();
        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}