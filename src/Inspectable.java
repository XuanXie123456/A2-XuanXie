// Things that can be inspected
public interface Inspectable {
    void startInspection();
    void finishInspection();
    void recordInspectionResult(String result);
    boolean isClosedForInspection();
    String getInspectionResult();
}
