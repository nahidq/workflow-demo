/**
 * Stage type #2: Finance only gets involved for larger amounts. It overrides
 * the {@code appliesTo} hook so small requests skip this stage entirely.
 */
public class FinanceApprovalStage extends ApprovalStage {

    private final double reviewThreshold;
    private final double hardCeiling;

    public FinanceApprovalStage(double reviewThreshold, double hardCeiling) {
        super("Finance Approval");
        this.reviewThreshold = reviewThreshold;
        this.hardCeiling = hardCeiling;
    }

    @Override
    protected boolean appliesTo(ApprovalRequest request) {
        return request.getAmount() >= reviewThreshold;
    }

    @Override
    protected Decision evaluate(ApprovalRequest request) {
        if (request.getAmount() > hardCeiling) {
            return Decision.reject(getName(),
                    "amount exceeds the finance ceiling of " + hardCeiling);
        }
        return Decision.approve(getName(), "budget verified by finance");
    }
}
