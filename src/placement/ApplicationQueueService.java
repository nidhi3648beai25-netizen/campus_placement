
package placement;

import java.util.Queue;
import java.util.LinkedList;

public class ApplicationQueueService {

    private Queue<JobApplication> applicationQueue;

    public ApplicationQueueService() {
        applicationQueue = new LinkedList<>();
    }

    public void addApplication(JobApplication application) {

        applicationQueue.add(application);

        System.out.println("Application added to queue.");
    }

    public void processApplication() {

        if (applicationQueue.isEmpty()) {
            System.out.println("No applications in queue.");
            return;
        }

        JobApplication application = applicationQueue.poll();

        System.out.println("Processing Application ID: "
                           + application.getApplicationId());
    }

    public void displayQueue() {

        if (applicationQueue.isEmpty()) {
            System.out.println("Application queue is empty.");
            return;
        }

        System.out.println("Applications in queue:");

        for (JobApplication a : applicationQueue) {
            System.out.println(a.getApplicationId());
        }
    }
}
