
package placement;

import java.util.ArrayList;

public class TestPart4 {

    public static void main(String[] args) {

        // 1. Creating placement records
        System.out.println("\n===== PLACEMENT RECORDS =====");

        ArrayList<PlacementRecord> placements = new ArrayList<>();

        PlacementRecord p1 = new PlacementRecord(
            1, 101, "Rahul", "TCS", "Java Developer", 6.5
        );

        PlacementRecord p2 = new PlacementRecord(
            2, 102, "Priya", "Infosys", "Software Engineer", 8.0
        );

        PlacementRecord p3 = new PlacementRecord(
            3, 103, "Aman", "Wipro", "Developer", 5.5
        );

        placements.add(p1);
        placements.add(p2);
        placements.add(p3);

        // 2. Testing PlacementComparator and PlacementSortingService
        System.out.println("\n===== SORTING PLACEMENTS =====");

        PlacementSortingService sortingService =
            new PlacementSortingService();

        sortingService.sortPlacements(placements);
        sortingService.displaySortedPlacements(placements);

        // 3. Testing ApplicationQueueService
        System.out.println("\n===== APPLICATION QUEUE =====");

        ApplicationQueueService queueService =
            new ApplicationQueueService();

        JobApplication a1 = new JobApplication(101, 101, 1);
        JobApplication a2 = new JobApplication(102, 102, 2);
        JobApplication a3 = new JobApplication(103, 103, 3);

        queueService.addApplication(a1);
        queueService.addApplication(a2);
        queueService.addApplication(a3);

        queueService.displayQueue();

        queueService.processApplication();
        queueService.displayQueue();

        // 4. Testing GenericSearch
        System.out.println("\n===== GENERIC SEARCH =====");

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Priya");
        names.add("Aman");

        GenericSearch<String> search = new GenericSearch<>();

        int position = search.search(names, "Priya");

        if (position != -1) {
            System.out.println("Priya found at index: " + position);
        } else {
            System.out.println("Student not found.");
        }

        // 5. Testing FileStorageService
        System.out.println("\n===== FILE HANDLING =====");

        FileStorageService fileService =
            new FileStorageService();

        fileService.savePlacements(placements);
        fileService.readPlacements();

        // 6. Testing PlacementStatistics
        System.out.println("\n===== PLACEMENT STATISTICS =====");

        PlacementStatistics statistics =
            new PlacementStatistics();

        statistics.generateStatistics(placements);

        // 7. Testing PlacementNotificationThread
        System.out.println("\n===== MULTITHREADING =====");

        PlacementNotificationThread notification =
            new PlacementNotificationThread(
                "Congratulations! You have been selected for placement."
            );

        notification.start();

        try {
            notification.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }

        // 8. Testing SkillCollectionManager
        System.out.println("\n===== SKILL COLLECTION =====");

        SkillCollectionManager skillManager =
            new SkillCollectionManager();

        skillManager.addSkill("Java");
        skillManager.addSkill("Python");
        skillManager.addSkill("SQL");
        skillManager.addSkill("Java");

        skillManager.displaySkills();

        System.out.println("\n===== PART 4 TEST COMPLETED =====");
    }
}
