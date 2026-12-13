
package placement;

import java.util.ArrayList;

public class PlacementService {

    private ArrayList<PlacementRecord> records;

    public PlacementService(ArrayList<PlacementRecord> records) {
        this.records = records;
    }

    public void addPlacement(PlacementRecord record)
            throws ValidationException {

        if (record.getStudentId() <= 0) {
            throw new ValidationException("Invalid student ID.");
        }

        if (record.getPackageAmount() <= 0) {
            throw new ValidationException("Invalid package amount.");
        }

        for (PlacementRecord p : records) {

            if (p.getStudentId() == record.getStudentId()) {
                throw new ValidationException(
                    "Student is already placed."
                );
            }
        }

        records.add(record);

        System.out.println("Placement record added successfully!");
    }

    public void displayPlacements() {

        if (records.isEmpty()) {
            System.out.println("No placement records available.");
            return;
        }

        for (PlacementRecord p : records) {
            p.displayDetails();
        }
    }

    public int getTotalPlacements() {
        return records.size();
    }
}
