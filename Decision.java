/**
 * The result a stage hands back. Immutable, with factory methods so the
 * call sites read clearly (Decision.approve(...), Decision.reject(...)).
 */
public class Decision {

    public enum Outcome { APPROVED, REJECTED, SKIPPED }

    private final String stage;
    private final Outcome outcome;
    private final String reason;

    private Decision(String stage, Outcome outcome, String reason) {
        this.stage = stage;
        this.outcome = outcome;
        this.reason = reason;
    }

    public static Decision approve(String stage, String reason) {
        return new Decision(stage, Outcome.APPROVED, reason);
    }

    public static Decision reject(String stage, String reason) {
        return new Decision(stage, Outcome.REJECTED, reason);
    }

    public static Decision skip(String stage) {
        return new Decision(stage, Outcome.SKIPPED, "stage not applicable");
    }

    public String getStage()    { return stage; }
    public Outcome getOutcome() { return outcome; }
    public String getReason()   { return reason; }

    public boolean isApproved() { return outcome == Outcome.APPROVED; }
    public boolean isRejected() { return outcome == Outcome.REJECTED; }
}
