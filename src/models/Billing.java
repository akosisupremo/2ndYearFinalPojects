package models;

import java.math.BigDecimal;

public class Billing {
    private int billingId; // auto_increment in DB
    private int studentId;
    private double totalFee;
    private double amountPaid;
    private double  AmountPaid;
    // balance is stored/generated in DB

    public Billing(int billingId, int studentId, double totalFee,double AmountPaid) {
        this.billingId = billingId;
        this.studentId = studentId;
        this.totalFee = totalFee;
        this.AmountPaid= AmountPaid;
    }

    public Billing(int studentId, double totalFee, double AmountPaid) {
        this(0, studentId, totalFee,AmountPaid);
    }
   
    public int getBillingId() { return billingId; }
    public int getStudentId() { return studentId; }
    public double getTotalFee() { return totalFee; }
   public double getAmountPaid() { return totalFee; }


    public void setBillingId(int billingId) { this.billingId = billingId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }
    public void setAmountPaid(double AmountPaid ) { this.AmountPaid = AmountPaid; }

}
