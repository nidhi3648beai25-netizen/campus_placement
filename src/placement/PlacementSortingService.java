
package placement;

import java.util.ArrayList;
import java.util.Collections;

public class PlacementSortingService {

    public void sortPlacements(ArrayList<PlacementRecord> records) {

        Collections.sort(records, new PlacementComparator());

        System.out.println("Placements sorted by package (highest first).");
    }

    public void displaySortedPlacements(ArrayList<PlacementRecord> records) {

        for (PlacementRecord p : records) {
            p.displayDetails();
        }
    }
}
