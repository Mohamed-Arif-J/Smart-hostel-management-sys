package dao;

import db.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public String addStudent(String name, String department, String phone, String email,
                             String username, String password, int roomId) {
        String checkUserQuery = "SELECT user_id FROM users WHERE username = ?";
        String insertUser = "INSERT INTO users (username, password, role) VALUES (?, ?, 'student')";
        String insertStudent = "INSERT INTO students (user_id, name, department, phone, email, room_id) VALUES (?, ?, ?, ?, ?, ?)";
        String updateRoom = "UPDATE rooms SET occupied = occupied + 1 WHERE room_id = ? AND occupied < capacity";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            PreparedStatement checkUserPst = con.prepareStatement(checkUserQuery);
            checkUserPst.setString(1, username);
            ResultSet checkRs = checkUserPst.executeQuery();

            if (checkRs.next()) {
                return "Username already exists";
            }

            PreparedStatement pstUser = con.prepareStatement(insertUser, PreparedStatement.RETURN_GENERATED_KEYS);
            pstUser.setString(1, username);
            pstUser.setString(2, password);
            int userInserted = pstUser.executeUpdate();

            if (userInserted == 0) {
                con.rollback();
                return "Failed to create user";
            }

            ResultSet rs = pstUser.getGeneratedKeys();
            int userId = 0;
            if (rs.next()) {
                userId = rs.getInt(1);
            }

            PreparedStatement pstRoom = con.prepareStatement(updateRoom);
            pstRoom.setInt(1, roomId);
            int roomUpdated = pstRoom.executeUpdate();

            if (roomUpdated == 0) {
                con.rollback();
                return "Room is full";
            }

            PreparedStatement pstStudent = con.prepareStatement(insertStudent);
            pstStudent.setInt(1, userId);
            pstStudent.setString(2, name);
            pstStudent.setString(3, department);
            pstStudent.setString(4, phone);
            pstStudent.setString(5, email);
            pstStudent.setInt(6, roomId);

            int studentInserted = pstStudent.executeUpdate();

            if (studentInserted == 0) {
                con.rollback();
                return "Failed to insert student details";
            }

            con.commit();
            return "Success";

        } catch (Exception e) {
            e.printStackTrace();
            return "Database error";
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();

        String query = "SELECT s.student_id, s.name, s.department, s.phone, s.email, r.room_number " +
                       "FROM students s LEFT JOIN rooms r ON s.room_id = r.room_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("room_number")
                );
                students.add(student);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    public int getStudentIdByUsername(String username) {
        int studentId = -1;

        String query = "SELECT s.student_id FROM students s " +
                       "JOIN users u ON s.user_id = u.user_id " +
                       "WHERE u.username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                studentId = rs.getInt("student_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return studentId;
    }

    public boolean hasMarkedAttendanceToday(int studentId) {
        boolean exists = false;

        String query = "SELECT attendance_id FROM attendance WHERE student_id = ? AND date = CURDATE()";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }

    public boolean updateStudent(int studentId, String name, String department, String phone, String email) {
        String query = "UPDATE students SET name = ?, department = ?, phone = ?, email = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, name);
            pst.setString(2, department);
            pst.setString(3, phone);
            pst.setString(4, email);
            pst.setInt(5, studentId);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteStudent(int studentId) {
        String getDetailsQuery = "SELECT user_id, room_id FROM students WHERE student_id = ?";
        String deleteStudentQuery = "DELETE FROM students WHERE student_id = ?";
        String deleteUserQuery = "DELETE FROM users WHERE user_id = ?";
        String updateRoomQuery = "UPDATE rooms SET occupied = occupied - 1 WHERE room_id = ? AND occupied > 0";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            int userId = -1;
            int roomId = -1;

            PreparedStatement getDetailsPst = con.prepareStatement(getDetailsQuery);
            getDetailsPst.setInt(1, studentId);
            ResultSet rs = getDetailsPst.executeQuery();

            if (rs.next()) {
                userId = rs.getInt("user_id");
                roomId = rs.getInt("room_id");
            } else {
                con.rollback();
                return false;
            }

            PreparedStatement deleteStudentPst = con.prepareStatement(deleteStudentQuery);
            deleteStudentPst.setInt(1, studentId);
            int studentDeleted = deleteStudentPst.executeUpdate();

            if (studentDeleted == 0) {
                con.rollback();
                return false;
            }

            if (roomId != -1) {
                PreparedStatement updateRoomPst = con.prepareStatement(updateRoomQuery);
                updateRoomPst.setInt(1, roomId);
                updateRoomPst.executeUpdate();
            }

            if (userId != -1) {
                PreparedStatement deleteUserPst = con.prepareStatement(deleteUserQuery);
                deleteUserPst.setInt(1, userId);
                deleteUserPst.executeUpdate();
            }

            con.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Student> getStudentsByRoomId(int roomId) {
    List<Student> students = new ArrayList<>();

    String query = "SELECT s.student_id, s.name, s.department, s.phone, s.email, r.room_number " +
                   "FROM students s " +
                   "LEFT JOIN rooms r ON s.room_id = r.room_id " +
                   "WHERE s.room_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query)) {

        pst.setInt(1, roomId);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("room_number")
            );
            students.add(student);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return students;
 }
}