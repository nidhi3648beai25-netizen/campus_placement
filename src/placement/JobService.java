
package placement;

import java.util.ArrayList;

public class JobService {

    private ArrayList<Job> jobs;
    private ArrayList<Company> companies;

    public JobService(ArrayList<Job> jobs,
                      ArrayList<Company> companies) {

        this.jobs = jobs;
        this.companies = companies;
    }

    public void addJob(Job job) throws ValidationException, NotFoundException {

        if (job.getRole().trim().isEmpty()) {
            throw new ValidationException("Job role cannot be empty.");
        }

        if (job.getMinimumCgpa() < 0 ||
            job.getMinimumCgpa() > 10) {

            throw new ValidationException("Invalid CGPA.");
        }

        boolean companyFound = false;

        for (Company c : companies) {

            if (c.getCompanyId() == job.getCompanyId()) {
                companyFound = true;
                break;
            }
        }

        if (!companyFound) {
            throw new NotFoundException("Company not found.");
        }

        jobs.add(job);

        System.out.println("Job added successfully!");
    }

    public Job findById(int id) throws NotFoundException {

        for (Job j : jobs) {

            if (j.getJobId() == id) {
                return j;
            }
        }

        throw new NotFoundException("Job not found.");
    }

    public void displayJobs() {

        if (jobs.isEmpty()) {
            System.out.println("No jobs available.");
            return;
        }

        for (Job j : jobs) {

            String companyName = "Unknown";

            for (Company c : companies) {

                if (c.getCompanyId() == j.getCompanyId()) {
                    companyName = c.getCompanyName();
                    break;
                }
            }

            j.displayDetails(companyName);
        }
    }
}
