package dao;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class AttendanceDAO {

    public boolean markAttendance(int studentId) {
        String query = "INSERT INTO attendance (student_id, date, status) VALUES (?, CURDATE(), 'Present')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public int getTodayAttendanceCount() {
    String query = "SELECT COUNT(*) AS total FROM attendance WHERE date = CURDATE() AND status = 'Present'";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query);
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            return rs.getInt("total");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return 0;
}
public java.util.List<model.AttendanceRecord> getTodayAttendanceRecords() {
    java.util.List<model.AttendanceRecord> records = new java.util.ArrayList<>();

    String query = "SELECT a.attendance_id, a.student_id, s.name, s.department, a.date, a.status " +
                   "FROM attendance a " +
                   "JOIN students s ON a.student_id = s.student_id " +
                   "WHERE a.date = CURDATE() AND a.status = 'Present' " +
                   "ORDER BY s.name";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {
            model.AttendanceRecord record = new model.AttendanceRecord(
                    rs.getInt("attendance_id"),
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("date"),
                    rs.getString("status")
            );
            records.add(record);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return records;
}
}