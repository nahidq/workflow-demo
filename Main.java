import java.util.List;
import java.util.Set;

/**
 * Wires the stages together and runs a few sample requests through the workflow.
 */
public class Main {

    public static void main(String[] args) {

        // The pipeline is just an ordered list of stages. Reorder, add, or
        // remove stages here without touching the engine or the stage classes.
        WorkflowEngine engine = new WorkflowEngine(List.of(
                new ManagerApprovalStage(5_000),
                new FinanceApprovalStage(5_000, 50_000),
                new ComplianceApprovalStage(Set.of("LEGAL", "GIFTS", "TRAVEL"))
        ));

        // 1. Small, ordinary expense -> manager approves, finance/compliance skip.
        engine.run(new ApprovalRequest("REQ-1", "alice", 1_200, "OFFICE"));

        // 2. Large expense in a sensitive category -> all three stages engage.
        engine.run(new ApprovalRequest("REQ-2", "bob", 18_000, "TRAVEL"));

        // 3. Above the finance ceiling -> rejected at the finance stage.
        engine.run(new ApprovalRequest("REQ-3", "carol", 75_000, "EQUIPMENT"));
    }
}
