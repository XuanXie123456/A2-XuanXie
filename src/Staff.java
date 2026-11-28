public class Staff {
    private final int staffId;
    private final String name;
    private final int age;
    private final String role;

    // Create staff
    public Staff(int staffId, String name, int age, String role) {
        if (staffId <= 0 || age < 0) {
            throw new IllegalArgumentException("ID and age must be positive");
        }
        this.staffId = staffId;
        this.name = name;
        this.age = age;
        this.role = role;
    }

    public int getStaffId() { return staffId; }
    public String getName() { return name; }
    public String getRole() { return role; }

    // Staff inspect inspectable items
    public void performInspection(Inspectable target, String result) {
        target.startInspection();
        System.out.println("【Staff " + name + "】Start inspection");
        target.recordInspectionResult(result);
        target.finishInspection();
        System.out.println("【Staff " + name + "】Inspection finished");
    }

    @Override
    public String toString() {
        return "Staff{id=" + staffId + ", name='" + name + "', age=" + age + ", role='" + role + "'}";
    }
}
