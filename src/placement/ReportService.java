package placement;

import java.util.ArrayList;

/** Generates summary reports from the current placement data. */
public class ReportService {

    private final ArrayList<Company> companies;
    private final ArrayList<Job> jobs;
    private final ArrayList<JobApplication> applications;
    private final ArrayList<PlacementRecord> placements;

    public ReportService(ArrayList<Company> companies, ArrayList<Job> jobs,
                         ArrayList<JobApplication> applications,
                         ArrayList<PlacementRecord> placements) {
        this.companies = companies;
        this.jobs = jobs;
        this.applications = applications;
        this.placements = placements;
    }

    public void generateReport() {
        System.out.println("\n===== PLACEMENT REPORT =====");
        System.out.println("Total Companies: " + companies.size());
        System.out.println("Total Jobs: " + jobs.size());
        System.out.println("Total Applications: " + applications.size());
        System.out.println("Total Students Placed: " + placements.size());
        System.out.println("============================");
    }
}
