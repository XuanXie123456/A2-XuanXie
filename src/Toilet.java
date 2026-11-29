public class Toilet implements Inspectable {
    private final String toiletId;
    private boolean closedForInspection;
    private String lastInspectionResult;

    public Toilet(String toiletId) {
        this.toiletId = toiletId;
    }

    @Override
    public void startInspection() {
        closedForInspection = true;
        System.out.println("[Inspect] Toilet " + toiletId + " closed for check");
    }

    @Override
    public void finishInspection() {
        closedForInspection = false;
        System.out.println("[Inspect] Toilet " + toiletId + " open again");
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
