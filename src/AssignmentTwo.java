import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class AssignmentTwo {
    public static void main(String[] args) throws InterruptedException {
        // Part 1: Model people
        System.out.println("\n PART 1 ");
        Staff s1 = new Staff(101, "Alice", 32, "Ride Operator");
        Visitor v1 = new Visitor(1, "Tom", 12, "Child");
        Visitor v2 = new Visitor(2, "Bob", 25, "Adult");
        Visitor v3 = new Visitor(3, "Lily", 8, "Child");
        System.out.println(s1);
        System.out.println(v1);
        List<Visitor> visitors = new ArrayList<>(List.of(v2, v1, v3));
        Collections.sort(visitors);
        System.out.println("Visitors sorted by age:");
        visitors.forEach(System.out::println);

        // Part 2: Attractions & Inspectable
        System.out.println("\n PART 2 ");
        Ride rollerCoaster = new Ride("R01", "RollerCoaster", 4);
        Show circus = new Show("S01", "Circus Show", 6);
        Toilet t1 = new Toilet("T01");
        rollerCoaster.assignOperator(s1);
        rollerCoaster.removeOperator();
        s1.performInspection(rollerCoaster, "Safe");
        s1.performInspection(t1, "Clean");

        // Part 3: Waiting queue 
        System.out.println("\n PART 3 ");
        rollerCoaster.addVisitorToQueue(v1);
        rollerCoaster.addVisitorToQueue(v2);
        rollerCoaster.addVisitorToQueue(v3);
        rollerCoaster.displayQueue();
        rollerCoaster.serveNextVisitor();
        rollerCoaster.displayQueue();

        // Part 4: Visit history 
        System.out.println("\n PART 4 ");
        rollerCoaster.addToHistory(v1);
        rollerCoaster.addToHistory(v2);
        rollerCoaster.addToHistory(v1);
        rollerCoaster.hasVisitorInHistory(v1);
        System.out.println("Total history records: " + rollerCoaster.getHistoryCount());
        rollerCoaster.displayHistoryByAge();
        rollerCoaster.displayHistoryByNameAndId();

        // Part 5: Run attraction cycle
        System.out.println("\n PART 5 ");
        rollerCoaster.assignOperator(s1);
        rollerCoaster.runCycle();
        circus.assignOperator(s1);
        circus.runCycle();

        // Part 6: Park management
        System.out.println("\n PART 6 ");
        Park park = new Park();
        park.registerAttraction(rollerCoaster);
        park.registerAttraction(circus);
        park.getAttractionById("R01");
        park.printEachAttractionServedSeats();
        System.out.println("Unique visitors in park: " + park.getUniqueVisitorTotal());

        // Part 7: Backup and restore 
        System.out.println("\n PART 7 ");
        String savePath = "park_backup.txt";
        ParkBackup.savePark(park, savePath);
        Park loadedPark = ParkBackup.loadPark(savePath);
        ParkBackup.loadPark("wrongfile.txt");

        // Part 8: Concurrency 
        System.out.println("\n PART 8 ");
        AtomicInteger parkWideTotal = new AtomicInteger(0);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        Runnable runRide = () -> {
            rollerCoaster.runCycle();
            parkWideTotal.addAndGet(rollerCoaster.getMaxPerCycle());
        };
        Runnable runShow = () -> {
            circus.runCycle();
            parkWideTotal.addAndGet(circus.getMaxPerCycle());
        };
        pool.submit(runRide);
        pool.submit(runShow);
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Concurrency finished. Total park visitors: " + parkWideTotal.get());
    }
}
 