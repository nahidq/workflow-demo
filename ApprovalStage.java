/**
 * Base class for every approval stage.
 *
 * This holds the COMMON STRUCTURE that all stages share:
 *   1. log that the stage started
 *   2. decide whether the stage even applies to this request
 *   3. run the stage-specific evaluation
 *   4. record the outcome on the request's audit trail
 *
 * The skeleton lives in {@link #process(ApprovalRequest)} (a "template method").
 * Subclasses don't override that skeleton — they only fill in the parts that
 * differ: {@link #appliesTo} and {@link #evaluate}.
 */
public abstract class ApprovalStage {

    /** Human-readable name, e.g. "Manager Approval". Supplied by each subclass. */
    private final String name;

    protected ApprovalStage(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * The shared skeleton. Marked final so the common structure can't be
     * accidentally broken by a subclass — only the hooks below are overridable.
     */
    public final Decision process(ApprovalRequest request) {
        if (!appliesTo(request)) {
            request.record(name + ": SKIPPED (not applicable)");
            return Decision.skip(name);
        }

        Decision decision = evaluate(request);
        request.record(name + ": " + decision.getOutcome()
                + " — " + decision.getReason());
        return decision;
    }

    /**
     * Hook: does this stage need to run for this request?
     * Default is "always". Subclasses override when a stage is conditional.
     */
    protected boolean appliesTo(ApprovalRequest request) {
        return true;
    }

    /**
     * Hook: the stage-specific logic. Every concrete stage must implement this.
     */
    protected abstract Decision evaluate(ApprovalRequest request);
}
