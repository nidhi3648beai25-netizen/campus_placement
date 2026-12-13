
package placement;

public class Interview {

    private int interviewId;
    private int applicationId;
    private int interviewRound;
    private String interviewDate;
    private String interviewTime;
    private String mode;
    private String status;

    public Interview(int interviewId, int applicationId,
                     int interviewRound, String interviewDate,
                     String interviewTime, String mode) {

        this.interviewId = interviewId;
        this.applicationId = applicationId;
        this.interviewRound = interviewRound;
        this.interviewDate = interviewDate;
        this.interviewTime = interviewTime;
        this.mode = mode;
        this.status = "Scheduled";
    }

    public int getInterviewId() {
        return interviewId;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public int getInterviewRound() {
        return interviewRound;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayDetails() {

        System.out.println("Interview ID: " + interviewId);
        System.out.println("Application ID: " + applicationId);
        System.out.println("Interview Round: " + interviewRound);
        System.out.println("Date: " + interviewDate);
        System.out.println("Time: " + interviewTime);
        System.out.println("Mode: " + mode);
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}
