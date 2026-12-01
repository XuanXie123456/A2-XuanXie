import java.io.*;

public class ParkBackup {
    // Save park data to file
    public static boolean savePark(Park park, String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            for (Attraction a : park.getAllAttractions()) {
                pw.println(a.getAttractionId() + "," + a.getName() + "," + a.getClass().getSimpleName() + "," + a.getMaxPerCycle());
            }
            System.out.println("[Backup success] Saved to " + filePath);
            return true;
        } catch (IOException e) {
            System.out.println("[Backup fail] IO error: " + e.getMessage());
            return false;
        }
    }

    // Load park data from file
    public static Park loadPark(String filePath) {
        Park park = new Park();
        File f = new File(filePath);
        if (!f.exists()) {
            System.out.println("[Load fail] File not found");
            return park;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) {
                    System.out.println("[Load warning] Bad line skipped: " + line);
                    continue;
                }
                String aid = parts[0];
                String name = parts[1];
                String type = parts[2];
                int max = Integer.parseInt(parts[3]);
                Attraction att;
                if (type.equals("Ride")) {
                    att = new Ride(aid, name, max);
                } else {
                    att = new Show(aid, name, max);
                }
                park.registerAttraction(att);
            }
            System.out.println("[Load success] File loaded");
        } catch (IOException | NumberFormatException e) {
            System.out.println("[Load error] " + e.getMessage());
        }
        return park;
    }
}
