
import java.util.Scanner;

public class AssignmentTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Park park = new Park();
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n===== Amusement Park Menu =====");
            System.out.println("1. Add attraction");
            System.out.println("2. Find attraction by ID");
            System.out.println("3. Add visitor to attraction queue");
            System.out.println("4. Assign staff operator to attraction");
            System.out.println("5. Run one attraction cycle");
            System.out.println("6. Show waiting queue");
            System.out.println("7. Show visit history");
            System.out.println("8. Print all served seats & unique visitors");
            System.out.println("9. Backup park data");
            System.out.println("10. Restore park data");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input, please enter a number.");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Choose attraction type:");
                    System.out.println("1 - Ride");
                    System.out.println("2 - Show");
                    System.out.print("Type number: ");
                    String typeInput = scanner.nextLine();
                    System.out.print("Enter attraction ID: ");
                    String aid = scanner.nextLine();
                    System.out.print("Enter attraction name: ");
                    String attName = scanner.nextLine();
                    System.out.print("Enter max per cycle: ");
                    int max = scanner.nextInt();
                    scanner.nextLine();

                    Attraction newAtt;
                    if (typeInput.equals("1")) {
                        newAtt = new Ride(aid, attName, max);
                    } else if (typeInput.equals("2")) {
                        newAtt = new Show(aid, attName, max);
                    } else {
                        System.out.println("Wrong type, add cancelled.");
                        break;
                    }
                    park.registerAttraction(newAtt);
                    System.out.println("Successfully added: " + newAtt);
                    break;

                case 2:
                    System.out.print("Enter attraction ID to find: ");
                    String findId = scanner.nextLine();
                    park.getAttractionById(findId);
                    break;

                case 3:
                    System.out.print("Attraction ID to add visitor: ");
                    String queueId = scanner.nextLine();
                    Attraction targetAtt = park.getAttractionById(queueId);
                    if (targetAtt == null) {
                        System.out.println("Attraction not found.");
                        break;
                    }
                    System.out.print("Visitor ID: ");
                    int vid = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Visitor name: ");
                    String vName = scanner.nextLine();
                    System.out.print("Visitor age: ");
                    int vAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Ticket type: ");
                    String ticket = scanner.nextLine();
                    Visitor visitor = new Visitor(vid, vName, vAge, ticket);
                    targetAtt.addVisitorToQueue(visitor);
                    break;

                case 4:
                    System.out.print("Attraction ID: ");
                    String opId = scanner.nextLine();
                    Attraction opAtt = park.getAttractionById(opId);
                    if (opAtt == null) {
                        System.out.println("Attraction not found.");
                        break;
                    }
                    System.out.print("Staff ID: ");
                    int sid = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Staff name: ");
                    String sName = scanner.nextLine();
                    System.out.print("Staff age: ");
                    int sAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Staff role: ");
                    String role = scanner.nextLine();
                    Staff staff = new Staff(sid, sName, sAge, role);
                    opAtt.assignOperator(staff);
                    break;

                case 5:
                    System.out.print("Attraction ID to run one cycle: ");
                    String runId = scanner.nextLine();
                    Attraction runAtt = park.getAttractionById(runId);
                    if (runAtt == null) {
                        System.out.println("Attraction not found.");
                        break;
                    }
                    runAtt.runCycle();
                    break;

                case 6:
                    System.out.print("Attraction ID: ");
                    String qId = scanner.nextLine();
                    Attraction qAtt = park.getAttractionById(qId);
                    if (qAtt == null) {
                        System.out.println("Attraction not found.");
                        break;
                    }
                    qAtt.displayQueue();
                    break;

                case 7:
                    System.out.print("Attraction ID: ");
                    String hId = scanner.nextLine();
                    Attraction hAtt = park.getAttractionById(hId);
                    if (hAtt == null) {
                        System.out.println("Attraction not found.");
                        break;
                    }
                    System.out.println("1 - Sort by age");
                    System.out.println("2 - Sort by name + id");
                    String sortOpt = scanner.nextLine();
                    if (sortOpt.equals("1")) {
                        hAtt.displayHistoryByAge();
                    } else {
                        hAtt.displayHistoryByNameAndId();
                    }
                    break;

                case 8:
                    park.printEachAttractionServedSeats();
                    System.out.println("Unique visitors in park: " + park.getUniqueVisitorTotal());
                    break;

                case 9:
                    ParkBackup.savePark(park, "park_backup.txt");
                    break;

                case 10:
                    park = ParkBackup.loadPark("park_backup.txt");
                    break;

                case 0:
                    keepRunning = false;
                    System.out.println("Program exit.");
                    break;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
        scanner.close();
    }
}
