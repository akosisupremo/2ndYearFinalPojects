package managers;

import dao.PaymentDAO;
import models.Payment;

import java.util.List;

public class PaymentManager  {
    private PaymentDAO dao = new PaymentDAO();

    public int addPayment(Payment p) {
        return dao.addPayment(p);
    }

    public List<Payment> getAllPayments() {
        return dao.getAll();
    }

    public boolean deletePayment(int id) {
        return dao.deletePayment(id);
    }
    
    public Payment findPayment(int id) {
        return dao.findById(id);
    }

    public boolean updatePayment(Payment p) {
        return dao.updatePayment(p);
    }

    public List<Payment> getPaymentsByStudent(int sid) {
        return dao.findByStudentId(sid);
    }

}

