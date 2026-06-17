import java.util.Set;

/**
 * Stage type #3: compliance review for sensitive spending categories.
 * Same base structure, completely different rule set.
 */
public class ComplianceApprovalStage extends ApprovalStage {

    private final Set<String> sensitiveCategories;

    public ComplianceApprovalStage(Set<String> sensitiveCategories) {
        super("Compliance Approval");
        this.sensitiveCategories = sensitiveCategories;
    }

    @Override
    protected boolean appliesTo(ApprovalRequest request) {
        return sensitiveCategories.contains(request.getCategory());
    }

    @Override
    protected Decision evaluate(ApprovalRequest request) {
        // Toy rule: sensitive categories are allowed but flagged for the record.
        return Decision.approve(getName(),
                "sensitive category '" + request.getCategory()
                        + "' reviewed and cleared");
    }
}
