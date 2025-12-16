package managers;

import dao.BillingDAO;
import models.Billing;

import java.util.List;

public class BillingManager{
    private BillingDAO dao = new BillingDAO();

    public int addBilling(Billing billing) {
        return dao.addBilling(billing);
    }

    public Billing getBilling(int student_id) {
        return dao.findById(student_id);
    }

    public List<Billing> getAll() {
        return dao.viewAll();
    }

    public boolean updateBilling(Billing b) {
        return dao.updateBilling(b);
    }

    public boolean deleteBilling(int id) {
        return dao.deleteBilling(id);
    }
}
