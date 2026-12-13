
package placement;

import java.util.Comparator;

public class PlacementComparator implements Comparator<PlacementRecord> {

    @Override
    public int compare(PlacementRecord p1, PlacementRecord p2) {

        return Double.compare(
            p2.getPackageAmount(),
            p1.getPackageAmount()
        );
    }
}
