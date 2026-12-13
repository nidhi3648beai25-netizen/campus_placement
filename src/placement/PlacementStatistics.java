
package placement;

import java.util.ArrayList;

public class PlacementStatistics {

    public void generateStatistics(ArrayList<PlacementRecord> records) {

        if (records.isEmpty()) {
            System.out.println("No placement data available.");
            return;
        }

        long totalStudents = records.stream().count();

        double averagePackage = records.stream()
                .mapToDouble(p -> p.getPackageAmount())
                .average()
                .orElse(0);

        double highestPackage = records.stream()
                .mapToDouble(p -> p.getPackageAmount())
                .max()
                .orElse(0);

        System.out.println("\n===== PLACEMENT STATISTICS =====");

        System.out.println("Total Students Placed: " + totalStudents);

        System.out.println("Average Package: " + averagePackage + " LPA");

        System.out.println("Highest Package: " + highestPackage + " LPA");

        System.out.println("================================");
    }
}
