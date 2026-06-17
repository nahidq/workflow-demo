/**
 * Stage type #1: a manager signs off on routine spending, but anything above
 * their authority limit is escalated (rejected here, to be handled upstream).
 */
public class ManagerApprovalStage extends ApprovalStage {

    private final double approvalLimit;

    public ManagerApprovalStage(double approvalLimit) {
        super("Manager Approval");
        this.approvalLimit = approvalLimit;
    }

    @Override
    protected Decision evaluate(ApprovalRequest request) {
        if (request.getAmount() <= approvalLimit) {
            return Decision.approve(getName(),
                    "within manager limit of " + approvalLimit);
        }
        return Decision.reject(getName(),
                "amount " + request.getAmount()
                        + " exceeds manager limit of " + approvalLimit);
    }
}
