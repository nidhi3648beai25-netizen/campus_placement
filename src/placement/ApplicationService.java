
package placement;

import java.util.ArrayList;

public class ApplicationService {

    private ArrayList<JobApplication> applications;
    private ArrayList<Student> students;
    private ArrayList<Job> jobs;

    private EligibilityChecker checker;

    public ApplicationService(
            ArrayList<JobApplication> applications,
            ArrayList<Student> students,
            ArrayList<Job> jobs) {

        this.applications = applications;
        this.students = students;
        this.jobs = jobs;

        checker = new EligibilityChecker();
    }

    public void applyForJob(int studentId, int jobId)
            throws ValidationException,
                   DuplicateApplicationException,
                   NotFoundException {

        Student student = null;
        Job job = null;

        // Finding student
        for (Student s : students) {

            if (s.getId() == studentId) {
                student = s;
                break;
            }
        }

        // Finding job
        for (Job j : jobs) {

            if (j.getJobId() == jobId) {
                job = j;
                break;
            }
        }

        if (student == null) {
            throw new NotFoundException("Student not found.");
        }

        if (job == null) {
            throw new NotFoundException("Job not found.");
        }

        // Checking duplicate application
        for (JobApplication a : applications) {

            if (a.getStudentId() == studentId &&
                a.getJobId() == jobId) {

                throw new DuplicateApplicationException(
                    "You have already applied for this job."
                );
            }
        }

        // Checking eligibility
        if (!checker.isEligible(student, job)) {

            throw new ValidationException(
                checker.getReason(student, job)
            );
        }

        // Creating application
        int newId = applications.size() + 1;

        JobApplication application =
            new JobApplication(newId, studentId, jobId);

        applications.add(application);

        System.out.println("Application submitted successfully!");
    }

    public void displayApplications() {

        if (applications.isEmpty()) {
            System.out.println("No applications submitted.");
            return;
        }

        for (JobApplication a : applications) {
            a.displayDetails();
        }
    }
}
