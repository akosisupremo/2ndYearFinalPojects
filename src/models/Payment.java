package models;

import java.sql.Date;

public class Payment {
    private int paymentId; // auto_increment in DB
    private int studentId;
    private int billingId;
    private Date paymentDate;
    private double amount;
    private String paymentType;

    public Payment(int paymentId, int studentId, int billingId, Date paymentDate, double amount, String paymentType) {
        this.paymentId = paymentId;
        this.studentId = studentId;
        this.billingId = billingId;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentType = paymentType;
    }

    public Payment(int studentId, int billingId, Date paymentDate, double amount, String paymentType) {
        this(0, studentId, billingId, paymentDate, amount, paymentType);
    }

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public int getStudentId() { return studentId; }
    public int getBillingId() { return billingId; }
    public Date getPaymentDate() { return paymentDate; }
    public double getAmount() { return amount; }
    public String getPaymentType() { return paymentType; }

	
}