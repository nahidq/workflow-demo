import java.util.ArrayList;
import java.util.List;

/**
 * The thing flowing through the workflow (an expense report, a leave request,
 * a purchase order, etc.). Stages read its fields and stamp their decisions on it.
 */
public class ApprovalRequest {

    private final String id;
    private final String submitter;
    private final double amount;
    private final String category;

    private final List<String> auditTrail = new ArrayList<>();

    public ApprovalRequest(String id, String submitter, double amount, String category) {
        this.id = id;
        this.submitter = submitter;
        this.amount = amount;
        this.category = category;
    }

    public String getId()        { return id; }
    public String getSubmitter() { return submitter; }
    public double getAmount()    { return amount; }
    public String getCategory()  { return category; }

    public void record(String entry) {
        auditTrail.add(entry);
    }

    public List<String> getAuditTrail() {
        return auditTrail;
    }
}
