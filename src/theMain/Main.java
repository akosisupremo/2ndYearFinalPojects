package theMain;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import admin.Login;
import managers.BillingManager;
import managers.PaymentManager;
import managers.ReportManager;
import managers.StudentManager;
import models.Payment;
import models.Student;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentManager studentMgr = new StudentManager();
    private static final BillingManager billingMgr = new BillingManager();
    private static final PaymentManager paymentMgr = new PaymentManager();
    private static final ReportManager reportMgr = new ReportManager();

    public static void main(String[] args) {
        while (true) {
            boolean loggedIn = Login.login();
            if (!loggedIn) {
                System.out.println("❌ Login failed. Try again.\n");
                continue;
            }

            int choice;
            do {
                showMainMenu();
                choice = safeInt();
                switch (choice) {
                    case 1 -> studentMenu();
                    case 2 -> billingMenu();
                    case 3 -> paymentMenu();
                    case 4 -> reportsMenu();
                    case 5 -> Login.logout();
                    default -> System.out.println("Invalid choice.");
                }
            } while (choice != 5);
        }
    }

    private static void showMainMenu() {
        System.out.println("====================================");
        System.out.println("SCHOOL PAYMENT AND BILLING SYSTEM");
        System.out.println("====================================");
        System.out.println("[1] Student Management");
        System.out.println("[2] Billing Management");
        System.out.println("[3] Payment Management");
        System.out.println("[4] Reports");
        System.out.println("[5] Log out");
        System.out.print("Enter Choice: ");
    }

    /* ---------- Student Menu ---------- */
    private static void studentMenu() {
        int c;
        do {
            System.out.println("\n-----STUDENT MANAGEMENT-----");
            System.out.println("[1] Add Student");
            System.out.println("[2] View All Students");
            System.out.println("[3] Update Student Information");
            System.out.println("[4] Delete Student Record");
            System.out.println("[5] Search Student");
            System.out.println("[6] Back to Main Menu");
            System.out.print("Enter Choice: ");
            c = safeInt();
            switch (c) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> searchStudent();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        } while (c != 6);
    }

    private static void billingMenu() {
        int c;
        do {
            System.out.println("\n----------- BILLING MANAGEMENT -----------");
            System.out.println("[1] Set Tuition Fees");
            System.out.println("[2] View All Students Bill");
            System.out.println("[3] Update Billing");
            System.out.println("[4] Delete Billing Record");
            System.out.println("[5] Search Student Bill");
            System.out.println("[6] Back to Main Menu");
            System.out.print("Enter Choice: ");
            c = safeInt();
            switch (c) {
                case 1 -> setBill();
                case 2 -> viewAllBilling();
                case 3 -> updateBilling();
                case 4 -> deleteBilling();
                case 5 -> searchBilling();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        } while (c != 6);
    }

    private static void paymentMenu() {
        int c;
        do {
            System.out.println("\n----------- PAYMENT MANAGEMENT -----------");
            System.out.println("[1] Record Payment");
            System.out.println("[2] View All Payments");
            System.out.println("[3] Update Payment");
            System.out.println("[4] Delete Payment Record");
            System.out.println("[5] Search Student Payment");
            System.out.println("[6] Back to Main Menu");
            System.out.print("Enter Choice: ");
            c = safeInt();
            switch (c) {
                case 1 -> recordPayment();
                case 2 -> viewAllPayments();
                case 3 -> updatePayment();
                case 4 -> deletePayment();
                case 5 -> searchPayment();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        } while (c != 6);
    }

    private static void reportsMenu() {
        int c;
        do {
            System.out.println("\n----------- REPORTS -----------");
            System.out.println("[1] Student List Report");
            System.out.println("[2] Billing Summary Report");
            System.out.println("[3] Payment Summary Report");
            System.out.println("[4] Students With Outstanding Balance");
            System.out.println("[5] Back to Main Menu");
            System.out.print("Enter Choice: ");
            c = safeInt();
            switch (c) {
                case 1 -> reportMgr.printStudentList();
                case 2 -> reportMgr.printBillingSummary();
                case 3 -> reportMgr.printPaymentSummary();
                case 4 -> reportMgr.printOutstandingBalance();
                case 5 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        } while (c != 5);
    }

    /* ---------- Student Flows ---------- */
    private static void addStudent() {
        System.out.print("Enter Student ID (int): ");
        int id = safeInt();

        System.out.print("Enter Name: ");
        String name = safeString();

        System.out.print("Enter Year & Section: ");
        String ys = safeString();

        System.out.print("Enter Contact: ");
        String contact = safeString();

        System.out.print("Enter Department: ");
        String dept = safeString();

        Student student = new Student(id, name, ys, contact, dept);
        if (studentMgr.addStudent(student)) {
            System.out.println("Student added.");
        } else {
            System.out.println("Failed to add student!");
        }
    }

    private static void viewAllStudents() {
        List<Student> list = studentMgr.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : list) {
            s.displayInfo();
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = safeInt();

        Student std = studentMgr.findStudent(id);
        if (std == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new Name [" + std.getName() + "]: ");
        String name = sc.nextLine();
        if (!name.isEmpty()) std.setName(name);

        System.out.print("Enter new Year&Section [" + std.getYearAndSection() + "]: ");
        String ys = sc.nextLine();
        if (!ys.isEmpty()) std.setYearAndSection(ys);

        System.out.print("Enter new Contact [" + std.getContact() + "]: ");
        String cont = sc.nextLine();
        if (!cont.isEmpty()) std.setContact(cont);

        System.out.print("Enter new Department [" + std.getDepartment() + "]: ");
        String dept = sc.nextLine().trim();
        if (!dept.isEmpty()) std.setDepartment(dept);

        if (studentMgr.updateStudent(std)) {
            System.out.println("Updated.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = safeInt();

        if (studentMgr.deleteStudent(id)) {
            System.out.println("Deleted.");
        } else {
            System.out.println("Delete failed or not found.");
        }
    }

    private static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = safeInt();

        Student s = studentMgr.findStudent(id);
        if (s == null) {
            System.out.println("Not found.");
        } else {
            s.displayInfo();
        }
    }

    /* ---------- Billing Flows ---------- */
    private static void setBill() {
        System.out.print("Enter Student ID for billing: ");
        int studentid = safeInt();

        System.out.print("Enter Total Fee: ");
        double total = safeDouble();

        System.out.print("Enter Amount Paid (0 if none): ");
        double paid = safeDouble();

        models.Billing b = new models.Billing(studentid, total, paid);
        int successbilling = billingMgr.addBilling(b);
        if (successbilling == 1) {
            System.out.println("Successfully set billing for student " + studentid);
        }
    }

    private static void viewAllBilling() {
        List<models.Billing> list = billingMgr.getAll();
        if (list.isEmpty()) {
            System.out.println("No billing records.");
            return;
        }
        for (models.Billing b : list) {
            System.out.printf("%d | SID:%d | Total:%s | Paid:%s%n",
                    b.getBillingId(), b.getStudentId(), b.getTotalFee(), b.getAmountPaid());
        }
    }

    private static void updateBilling() {
        System.out.print("Enter student ID to update: ");
        int id = safeInt();

        models.Billing b = billingMgr.getBilling(id);
        if (b == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new Total Fee [" + b.getTotalFee() + "]: ");
        String line = sc.nextLine();
        double total = line.isEmpty() ? b.getTotalFee() : safeDouble(line);

        System.out.print("Enter new Amount Paid [" + b.getAmountPaid() + "]: ");
        String line2 = sc.nextLine();
        double paid = line2.isEmpty() ? b.getAmountPaid() : safeDouble(line2);

        b.setTotalFee(total);
        b.setAmountPaid(paid);

        if (billingMgr.updateBilling(b)) {
            System.out.println("Billing updated.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private static void deleteBilling() {
        System.out.print("Enter Billing ID to delete: ");
        int id = safeInt();

        if (billingMgr.deleteBilling(id)) {
            System.out.println("Deleted.");
        } else {
            System.out.println("Delete failed.");
        }
    }

    private static void searchBilling() {
        System.out.print("Enter student ID: ");
        int id = safeInt();

        models.Billing b = billingMgr.getBilling(id);
        if (b == null) {
            System.out.println("Not found.");
        } else {
            System.out.printf("%d | Student ID:%d | Total:%s | Paid:%s%n",
                    b.getBillingId(), b.getStudentId(), b.getTotalFee(), b.getAmountPaid());
        }
    }

    /* ---------- Payment Flows ---------- */
    private static void recordPayment() {
        System.out.print("Enter Student ID: ");
        int sid = safeInt();

        models.Billing billing = billingMgr.getBilling(sid);
        if (billing == null) {
            System.out.println("No billing record found for this student.");
            return;
        }

        System.out.println("Total Fee: " + billing.getTotalFee() + ", Already Paid: " + billing.getAmountPaid());

        System.out.print("Enter Payment Amount: ");
        double amt = safeDouble();
        if (amt <= 0) {
            System.out.println("Payment must be greater than 0.");
            return;
        }

        System.out.print("Enter Payment Type [cash / E-wallet]: ");
        String type = safeString();

        Payment p = new Payment(sid, billing.getBillingId(), new Date(System.currentTimeMillis()), amt, type);
        int paymentId = paymentMgr.addPayment(p);

        if (paymentId > 0) {
            billing.setAmountPaid(billing.getAmountPaid() + amt);
            if (billingMgr.updateBilling(billing)) {
                System.out.println("Payment recorded successfully. Payment ID: " + paymentId);
                System.out.println("Updated billing: Paid " + billing.getAmountPaid() + " / Total " + billing.getTotalFee());
            } else {
                System.out.println("Payment recorded, but failed to update billing.");
            }
        } else {
            System.out.println("Failed to record payment.");
        }
    }

    private static void viewAllPayments() {
        List<Payment> list = paymentMgr.getAllPayments();
        if (list.isEmpty()) {
            System.out.println("No payments.");
            return;
        }

        for (Payment p : list) {
            System.out.printf("%d | SID:%d | BID:%d | %s | %.2f | %s%n",
                    p.getPaymentId(), p.getStudentId(), p.getBillingId(),
                    p.getPaymentDate(), p.getAmount(), p.getPaymentType());
        }
    }

    private static void updatePayment() {
        System.out.print("Enter Student ID: ");
        int studentId = safeInt();

        List<Payment> payments = paymentMgr.getPaymentsByStudent(studentId);
        if (payments.isEmpty()) {
            System.out.println("No payments found for this student.");
            return;
        }

        Payment latest = payments.get(0);
        models.Billing billing = billingMgr.getBilling(studentId);
        if (billing == null) {
            System.out.println("Billing record not found.");
            return;
        }

        System.out.print("Enter new Amount [" + latest.getAmount() + "]: ");
        String line = sc.nextLine();
        double newAmount = line.isEmpty() ? latest.getAmount() : safeDouble(line);

        System.out.print("Enter new Payment Type [" + latest.getPaymentType() + "]: ");
        String newType = sc.nextLine().trim();
        if (newType.isEmpty()) newType = latest.getPaymentType();

        billing.setAmountPaid(billing.getAmountPaid() - latest.getAmount() + newAmount);

        Payment updated = new Payment(latest.getPaymentId(), studentId, latest.getBillingId(), latest.getPaymentDate(), newAmount, newType);

        if (paymentMgr.updatePayment(updated) && billingMgr.updateBilling(billing)) {
            System.out.println("Payment updated successfully. Paid " + billing.getAmountPaid() + " / Total " + billing.getTotalFee());
        } else {
            System.out.println("Update failed.");
        }
    }

    private static void deletePayment() {
        System.out.print("Enter Student ID: ");
        int studentId = safeInt();

        List<Payment> payments = paymentMgr.getPaymentsByStudent(studentId);
        if (payments.isEmpty()) {
            System.out.println("No payments found for this student.");
            return;
        }

        Payment latest = payments.get(0);
        models.Billing billing = billingMgr.getBilling(studentId);
        if (billing != null) {
            billing.setAmountPaid(billing.getAmountPaid() - latest.getAmount());
            billingMgr.updateBilling(billing);
        }

        if (paymentMgr.deletePayment(latest.getPaymentId())) {
            System.out.println("Latest payment deleted successfully. Updated Paid: " + (billing != null ? billing.getAmountPaid() : "N/A"));
        } else {
            System.out.println("Delete failed.");
        }
    }

    private static void searchPayment() {
        System.out.print("Enter Student ID: ");
        int sid = safeInt();

        List<Payment> list = paymentMgr.getPaymentsByStudent(sid);
        if (list.isEmpty()) {
            System.out.println("No payment records found for this student.");
            return;
        }

        System.out.println("\nPayment Records:");
        for (Payment p : list) {
            System.out.printf("%d | SID:%d | BID:%d | %s | %.2f | %s%n",
                    p.getPaymentId(), p.getStudentId(), p.getBillingId(),
                    p.getPaymentDate(), p.getAmount(), p.getPaymentType());
        }
    }

    
    private static int safeInt() {
        while (true) {
            try {
                String input = sc.nextLine().trim();
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    private static double safeDouble() {
        while (true) {
            try {
                String input = sc.nextLine().trim();
                return Double.parseDouble(input);
            } catch (Exception e) {
                System.out.print("Invalid amount. Try again: ");
            }
        }
    }

    private static double safeDouble(String value) {
        try {
            return Double.parseDouble(value.trim());
        } catch (Exception e) {
            System.out.println("Invalid number. Keeping previous value.");
            return 0;
        }
    }

    private static String safeString() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("Input cannot be empty. Try again: ");
        }
    }
}
