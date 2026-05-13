package dao;

import db.DBConnection;
import model.Fee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FeeDAO {

    public Fee getFeeByStudentId(int studentId) {
        String query = "SELECT * FROM fees WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Fee(
                        rs.getInt("fee_id"),
                        rs.getDouble("total_fee"),
                        rs.getDouble("paid_amount"),
                        rs.getString("due_date"),
                        rs.getDouble("fine"),
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}