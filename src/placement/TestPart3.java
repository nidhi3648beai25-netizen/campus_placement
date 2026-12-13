
package placement;

import java.util.ArrayList;

public class TestPart3 {

    public static void main(String[] args) {

        try {

            // Creating student
            Student student = new Student(
                101, "Rahul", "rahul@gmail.com",
                "9876543210", "22CSE101", "CSE-AIML", 8.5
            );

            // Adding student skills
            student.addSkill("Java");
            student.addSkill("SQL");

            // Creating company
            Company company = new Company(
                1, "TCS", "Pune", "www.tcs.com"
            );

            // Creating job
            Job job = new Job(
                1, "Java Developer", 1, 7.0,
                "Java development role"
            );

            job.addRequiredSkill("Java");
            job.addRequiredSkill("SQL");

            // Creating job application
            ArrayList<JobApplication> applications = new ArrayList<>();

            JobApplication application = new JobApplication(
                1, student.getId(), job.getJobId()
            );

            applications.add(application);

            System.out.println("\n===== INTERVIEW TEST =====");

            // Creating interview
            ArrayList<Interview> interviews = new ArrayList<>();

            Interview interview = new Interview(
                1, 1, 1, "25-11-2026",
                "10:00 AM", "Online"
            );

            InterviewService interviewService =
                new InterviewService(interviews, applications);

            interviewService.scheduleInterview(interview);
            interviewService.displayInterviews();

            // Interview result
            System.out.println("\n===== INTERVIEW RESULT =====");

            InterviewResult result = new InterviewResult(
                1, 1, 85, "Good technical knowledge", "Selected"
            );

            result.displayDetails();

            // Creating offer
            System.out.println("\n===== OFFER TEST =====");

            ArrayList<Offer> offers = new ArrayList<>();

            Offer offer = new Offer(
                1, 1, "TCS", "Java Developer", 6.5
            );

            OfferService offerService =
                new OfferService(offers, applications);

            offerService.addOffer(offer);
            offerService.displayOffers();

            // Creating placement record
            System.out.println("\n===== PLACEMENT TEST =====");

            ArrayList<PlacementRecord> placements = new ArrayList<>();

            PlacementRecord placement = new PlacementRecord(
                1, student.getId(), "Rahul",
                "TCS", "Java Developer", 6.5
            );

            PlacementService placementService =
                new PlacementService(placements);

            placementService.addPlacement(placement);
            placementService.displayPlacements();

            System.out.println(
                "Total Placements: "
                + placementService.getTotalPlacements()
            );

            // Generating report
            System.out.println("\n===== FINAL REPORT =====");

            ArrayList<Company> companies = new ArrayList<>();
            ArrayList<Job> jobs = new ArrayList<>();

            companies.add(company);
            jobs.add(job);

            ReportService reportService = new ReportService(
                companies, jobs, applications, placements
            );

            reportService.generateReport();

        } catch (ValidationException | NotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
