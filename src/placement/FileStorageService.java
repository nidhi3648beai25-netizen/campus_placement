
package placement;

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileStorageService {

    public void savePlacements(ArrayList<PlacementRecord> records) {

        try (FileWriter writer = new FileWriter("placements.txt")) {

            for (PlacementRecord p : records) {

                writer.write(
                    p.getStudentId() + "," +
                    p.getPackageAmount() + "\n"
                );
            }

            System.out.println("Placement records saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void readPlacements() {

        try (FileReader reader = new FileReader("placements.txt")) {

            int character;

            System.out.println("\n===== SAVED PLACEMENT DATA =====");

            while ((character = reader.read()) != -1) {

                System.out.print((char) character);
            }

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
