public class Show extends Attraction {
    public Show(String attractionId, String name, int maxPerCycle) {
        super(attractionId, name, maxPerCycle);
    }

    // Show runs even if queue is empty
    @Override
    public boolean canRunCycle() {
        return getOperator() != null;
    }
}
