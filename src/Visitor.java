import java.util.Objects;

public class Visitor implements Comparable<Visitor> {
    private final int visitorId;
    private final String name;
    private final int age;
    private final String ticketType;

    // Create visitor
    public Visitor(int visitorId, String name, int age, String ticketType) {
        if (visitorId <= 0 || age < 0) {
            throw new IllegalArgumentException("ID and age must be positive");
        }
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
        this.ticketType = ticketType;
    }

    // Getters
    public int getVisitorId() { return visitorId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getTicketType() { return ticketType; }

    // Sort visitors by age
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.age, other.age);
    }

    // Check if two visitors are the same (use visitorId)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return visitorId == visitor.visitorId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(visitorId);
    }

    @Override
    public String toString() {
        return "Visitor{id=" + visitorId + ", name='" + name + "', age=" + age + ", ticket='" + ticketType + "'}";
    }
}
