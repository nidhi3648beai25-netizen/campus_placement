
package placement;

import java.util.ArrayList;

public class InterviewService {

    private ArrayList<Interview> interviews;
    private ArrayList<JobApplication> applications;

    public InterviewService(ArrayList<Interview> interviews,
                            ArrayList<JobApplication> applications) {

        this.interviews = interviews;
        this.applications = applications;
    }

    public void scheduleInterview(Interview interview)
            throws NotFoundException, ValidationException {

        boolean applicationFound = false;

        for (JobApplication a : applications) {

            if (a.getApplicationId() == interview.getApplicationId()) {
                applicationFound = true;
                break;
            }
        }

        if (!applicationFound) {
            throw new NotFoundException("Application not found.");
        }

        if (interview.getInterviewRound() <= 0) {
            throw new ValidationException("Invalid interview round.");
        }

        for (Interview i : interviews) {

            if (i.getInterviewId() == interview.getInterviewId()) {
                throw new ValidationException("Duplicate interview ID.");
            }
        }

        interviews.add(interview);

        System.out.println("Interview scheduled successfully!");
    }

    public void displayInterviews() {

        if (interviews.isEmpty()) {
            System.out.println("No interviews scheduled.");
            return;
        }

        for (Interview i : interviews) {
            i.displayDetails();
        }
    }
}
