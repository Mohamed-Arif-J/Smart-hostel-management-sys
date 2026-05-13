package dao;

import db.DBConnection;
import model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RoomDAO {

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();

        String query = "SELECT room_id, room_number, capacity, occupied FROM rooms";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_number"),
                        rs.getInt("capacity"),
                        rs.getInt("occupied")
                );
                rooms.add(room);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rooms;
    }

    public Map<String, Integer> getAvailableRooms() {
        Map<String, Integer> roomMap = new LinkedHashMap<>();

        String query = "SELECT room_id, room_number FROM rooms WHERE occupied < capacity ORDER BY room_number";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                roomMap.put(rs.getString("room_number"), rs.getInt("room_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return roomMap;
    }
}