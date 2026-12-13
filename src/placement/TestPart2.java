
package placement;

import java.util.ArrayList;

public class TestPart2 {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Company> companies = new ArrayList<>();
        ArrayList<Job> jobs = new ArrayList<>();
        ArrayList<JobApplication> applications = new ArrayList<>();

        // Creating student
        Student s = new Student(
            1, "Rahul", "rahul@gmail.com",
            "9876543210", "101", "CSE", 8.5
        );

        s.addSkill("Java");
        s.addSkill("SQL");

        students.add(s);

        // Creating company
        Company c = new Company(
            1, "TCS", "Pune", "www.tcs.com"
        );

        companies.add(c);

        // Creating job
        JobService jobService = new JobService(jobs, companies);

        Job j = new Job(
            1, "Java Developer", 1, 7.0,
            "Software Developer"
        );

        j.addRequiredSkill("Java");
        j.addRequiredSkill("SQL");

        // Adding job
        try {
            jobService.addJob(j);
        } catch (ValidationException | NotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Displaying jobs
        jobService.displayJobs();

        // Creating application service
        ApplicationService appService =
            new ApplicationService(applications, students, jobs);

        // Applying for job
        try {
            appService.applyForJob(1, 1);

            // Trying duplicate application
            appService.applyForJob(1, 1);

        } catch (ValidationException |
                 DuplicateApplicationException |
                 NotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // Displaying applications
        System.out.println("\n===== APPLICATION DETAILS =====");

        appService.displayApplications();
    }
}
