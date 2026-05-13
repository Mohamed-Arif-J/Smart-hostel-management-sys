package model;

public class MealTicketRecord {
    private int ticketId;
    private int tokenNumber;
    private int studentId;
    private String studentName;
    private String department;

    public MealTicketRecord(int ticketId, int tokenNumber, int studentId, String studentName, String department) {
        this.ticketId = ticketId;
        this.tokenNumber = tokenNumber;
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }

    public int getTicketId() {
        return ticketId;
    }

    public int getTokenNumber() {
        return tokenNumber;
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
}