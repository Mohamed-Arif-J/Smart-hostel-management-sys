package dao;

import db.DBConnection;
import model.Menu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MenuDAO {

    public boolean addMenu(String mealType, String items) {
        String checkQuery = "SELECT menu_id FROM menu WHERE meal_date = CURDATE() AND meal_type = ?";
        String insertQuery = "INSERT INTO menu (meal_date, meal_type, items) VALUES (CURDATE(), ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement checkPst = con.prepareStatement(checkQuery);
            checkPst.setString(1, mealType);
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                return false;
            }

            PreparedStatement insertPst = con.prepareStatement(insertQuery);
            insertPst.setString(1, mealType);
            insertPst.setString(2, items);

            int rows = insertPst.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Menu> getTodayMenu() {
        List<Menu> menuList = new ArrayList<>();

        String query = "SELECT * FROM menu WHERE meal_date = CURDATE() " +
                       "ORDER BY FIELD(meal_type, 'Breakfast', 'Lunch', 'Dinner')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Menu menu = new Menu(
                        rs.getInt("menu_id"),
                        rs.getString("meal_date"),
                        rs.getString("meal_type"),
                        rs.getString("items")
                );
                menuList.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }
}