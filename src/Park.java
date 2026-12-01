import java.util.*;

public class Park {
    private final Map<String, Attraction> attractionMap;

    public Park() {
        attractionMap = new HashMap<>();
    }

    // Add attraction to park
    public void registerAttraction(Attraction a) {
        attractionMap.put(a.getAttractionId(), a);
        System.out.println("[Park register] Add: " + a);
    }

    // Find attraction by ID
    public Attraction getAttractionById(String id) {
        Attraction a = attractionMap.get(id);
        System.out.println("[Find attraction] ID=" + id + " -> " + (a == null ? "not found" : a));
        return a;
    }

    // Print served seats for each attraction
    public void printEachAttractionServedSeats() {
        System.out.println("==== Attraction Served Seats ====");
        for (Attraction a : attractionMap.values()) {
            System.out.println(a.getName() + " : " + a.getHistoryCount() + " seats");
        }
    }

    // Count unique visitors in whole park
    public int getUniqueVisitorTotal() {
        Set<Visitor> allUnique = new HashSet<>();
        for (Attraction a : attractionMap.values()) {
            allUnique.addAll(a.getVisitHistory());
        }
        return allUnique.size();
    }

    public Collection<Attraction> getAllAttractions() {
        return attractionMap.values();
    }
}
