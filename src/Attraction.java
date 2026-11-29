import java.util.*;

public abstract class Attraction {
    private final String attractionId;
    private final String name;
    private final int maxPerCycle;
    private Staff operator;
    private final Queue<Visitor> waitingLine;
    private final List<Visitor> visitHistory;
    private int cycleCount;

    // Create attraction
    public Attraction(String attractionId, String name, int maxPerCycle) {
        this.attractionId = attractionId;
        this.name = name;
        this.maxPerCycle = maxPerCycle;
        this.waitingLine = new LinkedList<>();
        this.visitHistory = new ArrayList<>();
        this.cycleCount = 0;
    }

    // Add visitor to queue
    public void addVisitorToQueue(Visitor v) {
        waitingLine.offer(v);
        System.out.println("[Queue] " + v + " joined " + name);
    }

    // Get next visitor from queue
    public Visitor serveNextVisitor() {
        Visitor v = waitingLine.poll();
        if (v != null) {
            System.out.println("[Serve] " + v + " is ready");
        } else {
            System.out.println("[Serve] Queue is empty");
        }
        return v;
    }

    // Show all waiting visitors
    public void displayQueue() {
        System.out.println("==== " + name + " Waiting Queue ====");
        if (waitingLine.isEmpty()) {
            System.out.println("Queue empty");
            return;
        }
        for (Visitor v : waitingLine) {
            System.out.println(v);
        }
    }

    public Queue<Visitor> getWaitingLine() {
        return waitingLine;
    }

    // Save visitor to history
    public void addToHistory(Visitor v) {
        visitHistory.add(v);
        System.out.println("[History] Save " + v);
    }

    // Check if visitor exists in history
    public boolean hasVisitorInHistory(Visitor v) {
        boolean exist = visitHistory.contains(v);
        System.out.println("[Check History] " + v + (exist ? " found" : " not found"));
        return exist;
    }

    public int getHistoryCount() {
        return visitHistory.size();
    }

    // Show history sorted by age
    public void displayHistoryByAge() {
        System.out.println("==== " + name + " History (sorted by age) ====");
        List<Visitor> copy = new ArrayList<>(visitHistory);
        Collections.sort(copy);
        copy.forEach(System.out::println);
    }

    // Show history sorted by name then visitor ID
    public void displayHistoryByNameAndId() {
        System.out.println("==== " + name + " History (sorted by name + id) ====");
        List<Visitor> copy = new ArrayList<>(visitHistory);
        copy.sort(Comparator.comparing(Visitor::getName).thenComparingInt(Visitor::getVisitorId));
        copy.forEach(System.out::println);
    }

    public List<Visitor> getVisitHistory() {
        return visitHistory;
    }

    // Rule: can this attraction run one cycle?
    public abstract boolean canRunCycle();

    // Run one service cycle
    public void runCycle() {
        if (operator == null) {
            System.out.println("[Run reject] " + name + " has no operator");
            return;
        }
        if (!canRunCycle()) {
            System.out.println("[Run reject] " + name + " cannot run now");
            return;
        }
        int take = Math.min(maxPerCycle, waitingLine.size());
        System.out.println("[Cycle start] " + name + ", take " + take + " visitors");
        for (int i = 0; i < take; i++) {
            Visitor v = serveNextVisitor();
            if (v != null) addToHistory(v);
        }
        cycleCount++;
        System.out.println("[Cycle done] " + name + ", total cycles: " + cycleCount);
    }

    // Assign or remove operator
    public void assignOperator(Staff s) {
        this.operator = s;
        System.out.println("[Operator] " + name + " assigned: " + s);
    }

    public void removeOperator() {
        System.out.println("[Operator] " + name + " operator removed");
        this.operator = null;
    }

    public Staff getOperator() { return operator; }
    public String getAttractionId() { return attractionId; }
    public String getName() { return name; }
    public int getCycleCount() { return cycleCount; }
    public int getMaxPerCycle() { return maxPerCycle; }

    @Override
    public String toString() {
        return "Attraction{id='" + attractionId + "', name='" + name + "'}";
    }
}
