package managers;

import dao.ReportDAO;

public class ReportManager {

    public void printStudentList() {
        ReportDAO.reportStudentList();
    }

    public void printBillingSummary() {
        ReportDAO.reportBillingSummary();
    }

    public void printPaymentSummary() {
        ReportDAO.reportPaymentSummary();
    }

    public void printOutstandingBalance() {
        ReportDAO.reportOutstandingBalance();
    }
}
