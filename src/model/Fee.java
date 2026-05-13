package model;

public class Fee {
    private int feeId;
    private double totalFee;
    private double paidAmount;
    private String dueDate;
    private double fine;
    private String status;

    public Fee(int feeId, double totalFee, double paidAmount, String dueDate, double fine, String status) {
        this.feeId = feeId;
        this.totalFee = totalFee;
        this.paidAmount = paidAmount;
        this.dueDate = dueDate;
        this.fine = fine;
        this.status = status;
    }

    public int getFeeId() {
        return feeId;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public String getDueDate() {
        return dueDate;
    }

    public double getFine() {
        return fine;
    }

    public String getStatus() {
        return status;
    }

    public double getBalanceAmount() {
        return totalFee + fine - paidAmount;
    }
}