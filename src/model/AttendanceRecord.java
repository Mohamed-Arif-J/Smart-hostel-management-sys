package model;

public class AttendanceRecord {
    private int attendanceId;
    private int studentId;
    private String studentName;
    private String department;
    private String date;
    private String status;

    public AttendanceRecord(int attendanceId, int studentId, String studentName, String department, String date, String status) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.date = date;
        this.status = status;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }
}