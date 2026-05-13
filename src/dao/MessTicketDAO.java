package dao;

import db.DBConnection;
import model.MealTicketRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MessTicketDAO {

    public boolean hasTicketForMeal(int studentId, String mealType) {
        String query = "SELECT ticket_id FROM mess_tickets WHERE student_id = ? AND meal_date = CURDATE() AND meal_type = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            pst.setString(2, mealType);

            ResultSet rs = pst.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getNextTokenNumber(String mealType) {
        String query = "SELECT COALESCE(MAX(token_number), 0) + 1 AS next_token FROM mess_tickets WHERE meal_date = CURDATE() AND meal_type = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, mealType);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("next_token");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 1;
    }

    public boolean generateTicket(int studentId, String mealType, int tokenNumber) {
        String query = "INSERT INTO mess_tickets (student_id, meal_date, meal_type, token_number) VALUES (?, CURDATE(), ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            pst.setString(2, mealType);
            pst.setInt(3, tokenNumber);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getMealCount(String mealType) {
        String query = "SELECT COUNT(*) AS total FROM mess_tickets WHERE meal_date = CURDATE() AND meal_type = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, mealType);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public List<MealTicketRecord> getMealRegistrations(String mealType) {
        List<MealTicketRecord> list = new ArrayList<>();

        String query = "SELECT mt.ticket_id, mt.token_number, s.student_id, s.name, s.department " +
                       "FROM mess_tickets mt " +
                       "JOIN students s ON mt.student_id = s.student_id " +
                       "WHERE mt.meal_date = CURDATE() AND mt.meal_type = ? " +
                       "ORDER BY mt.token_number";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, mealType);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                MealTicketRecord record = new MealTicketRecord(
                        rs.getInt("ticket_id"),
                        rs.getInt("token_number"),
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("department")
                );
                list.add(record);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}