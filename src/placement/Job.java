package placement;
import java.util.ArrayList;

public class Job {

    private int jobId;
    private String role;
    private int companyId;
    private double minimumCgpa;
    private String description;

    private ArrayList<String> requiredSkills;

    public Job(int jobId, String role, int companyId,
               double minimumCgpa, String description) {

        this.jobId = jobId;
        this.role = role;
        this.companyId = companyId;
        this.minimumCgpa = minimumCgpa;
        this.description = description;

        requiredSkills = new ArrayList<>();
    }

    public int getJobId() {
        return jobId;
    }

    public String getRole() {
        return role;
    }

    public int getCompanyId() {
        return companyId;
    }

    public double getMinimumCgpa() {
        return minimumCgpa;
    }

    public ArrayList<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void addRequiredSkill(String skill) {
        requiredSkills.add(skill);
    }

    public void displayDetails(String companyName) {

        System.out.println("Job ID: " + jobId);
        System.out.println("Job Role: " + role);
        System.out.println("Company: " + companyName);
        System.out.println("Minimum CGPA: " + minimumCgpa);
        System.out.println("Description: " + description);
        System.out.println("Required Skills: " + requiredSkills);

        System.out.println("-------------------------");
    }
}