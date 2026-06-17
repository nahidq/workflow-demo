import java.util.List;

/**
 * Runs a request through an ordered list of stages. Because every stage shares
 * the same {@link ApprovalStage} base type, the engine treats them uniformly —
 * it never needs to know which concrete stage it's calling. Adding a new stage
 * type requires zero changes here.
 */
public class WorkflowEngine {

    private final List<ApprovalStage> stages;

    public WorkflowEngine(List<ApprovalStage> stages) {
        this.stages = stages;
    }

    /** Stops at the first rejection; otherwise the request is fully approved. */
    public boolean run(ApprovalRequest request) {
        System.out.println("=== Processing request " + request.getId()
                + " (" + request.getCategory() + ", $" + request.getAmount() + ") ===");

        for (ApprovalStage stage : stages) {
            Decision decision = stage.process(request);
            if (decision.isRejected()) {
                System.out.println("Request " + request.getId()
                        + " REJECTED at " + stage.getName());
                printTrail(request);
                return false;
            }
        }

        System.out.println("Request " + request.getId() + " APPROVED");
        printTrail(request);
        return true;
    }

    private void printTrail(ApprovalRequest request) {
        request.getAuditTrail().forEach(line -> System.out.println("   " + line));
        System.out.println();
    }
}
