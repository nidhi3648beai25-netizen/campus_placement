
package placement;

public class PlacementNotificationThread extends Thread {

    private String message;

    public PlacementNotificationThread(String message) {
        this.message = message;
    }

    @Override
    public void run() {

        System.out.println("\n===== PLACEMENT NOTIFICATION =====");

        System.out.println(message);

        System.out.println("Notification completed.");
    }
}
