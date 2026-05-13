package model;

public class Student {
    private int studentId;
    private String name;
    private String department;
    private String phone;
    private String email;
    private String roomNumber;

    public Student(int studentId, String name, String department, String phone, String email, String roomNumber) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.phone = phone;
        this.email = email;
        this.roomNumber = roomNumber;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getRoomNumber() {
        return roomNumber;
    }
}