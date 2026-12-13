
package placement;

public class InterviewResult {

    private int resultId;
    private int interviewId;
    private double marks;
    private String feedback;
    private String result;

    public InterviewResult(int resultId, int interviewId,
                           double marks, String feedback,
                           String result) {

        this.resultId = resultId;
        this.interviewId = interviewId;
        this.marks = marks;
        this.feedback = feedback;
        this.result = result;
    }

    public int getInterviewId() {
        return interviewId;
    }

    public String getResult() {
        return result;
    }

    public void displayDetails() {

        System.out.println("Result ID: " + resultId);
        System.out.println("Interview ID: " + interviewId);
        System.out.println("Marks: " + marks);
        System.out.println("Feedback: " + feedback);
        System.out.println("Result: " + result);
        System.out.println("-------------------------");
    }
}
