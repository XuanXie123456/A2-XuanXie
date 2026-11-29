public class Ride extends Attraction implements Inspectable {
    private boolean closedForInspection;
    private String lastInspectionResult;

    public Ride(String attractionId, String name, int maxPerCycle) {
        super(attractionId, name, maxPerCycle);
        this.closedForInspection = false;
    }

    // Ride runs only when queue not empty and not closed
    @Override
    public boolean canRunCycle() {
        return getOperator() != null && !getWaitingLine().isEmpty() && !closedForInspection;
    }

    @Override
    public void startInspection() {
        closedForInspection = true;
        System.out.println("[Inspect] Ride " + getName() + " closed for check");
    }

    @Override
    public void finishInspection() {
        closedForInspection = false;
        System.out.println("[Inspect] Ride " + getName() + " open again");
    }

    @Override
    public void recordInspectionResult(String result) {
        lastInspectionResult = result;
        System.out.println("[Inspect result] " + result);
    }

    @Override
    public boolean isClosedForInspection() {
        return closedForInspection;
    }

    @Override
    public String getInspectionResult() {
        return lastInspectionResult;
    }
}
 