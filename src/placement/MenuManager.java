package placement;

import java.util.ArrayList;
import java.util.Scanner;
import java.sql.SQLException;
import java.util.List;
import placement.database.DatabaseConnection;
import placement.database.StudentDAO;

/** Handles all console menus and user input for the placement portal. */
public class MenuManager {

    private final Scanner sc = new Scanner(System.in);

    public static int readInt(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    public static double readDouble(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public void start() {


        // Use the shared Scanner for both main and nested menus.

        // Creating collections
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Company> companies = new ArrayList<>();
        ArrayList<Job> jobs = new ArrayList<>();
        ArrayList<JobApplication> applications = new ArrayList<>();
        ArrayList<Interview> interviews = new ArrayList<>();
        ArrayList<Offer> offers = new ArrayList<>();
        ArrayList<PlacementRecord> placements = new ArrayList<>();

        // Creating services
        JobService jobService = new JobService(jobs, companies);

        ApplicationService applicationService =
            new ApplicationService(applications, students, jobs);

        InterviewService interviewService =
            new InterviewService(interviews, applications);

        OfferService offerService =
            new OfferService(offers, applications);

        PlacementService placementService =
            new PlacementService(placements);

        ReportService reportService =
            new ReportService(companies, jobs, applications, placements);

        PlacementStatistics statistics = new PlacementStatistics();

        PlacementSortingService sortingService =
            new PlacementSortingService();

        FileStorageService fileService =
            new FileStorageService();

        ApplicationQueueService queueService =
            new ApplicationQueueService();

        SkillCollectionManager skillManager =
            new SkillCollectionManager();

        boolean running = true;

        System.out.println("\n========================================");
        System.out.println("     CAMPUS PLACEMENT PORTAL");
        System.out.println("========================================");

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register Student");
            System.out.println("2. Add Company");
            System.out.println("3. Add Job");
            System.out.println("4. Display Available Jobs");
            System.out.println("5. Apply for Job");
            System.out.println("6. View Applications");
            System.out.println("7. Schedule Interview");
            System.out.println("8. View Interviews");
            System.out.println("9. Record Interview Result");
            System.out.println("10. Add Job Offer");
            System.out.println("11. View Job Offers");
            System.out.println("12. Add Placement Record");
            System.out.println("13. View Placement Records");
            System.out.println("14. Generate Placement Report");
            System.out.println("15. View Placement Statistics");
            System.out.println("16. Sort Placements by Package");
            System.out.println("17. Save Placement Data");
            System.out.println("18. Read Saved Placement Data");
            System.out.println("19. Process Application Queue");
            System.out.println("20. Manage Student Skills");
            System.out.println("21. Search Student Name");
            System.out.println("22. Send Placement Notification");
            System.out.println("23. MySQL Student CRUD (JDBC)");
            System.out.println("0. Exit");

            int choice = readInt(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:

                        System.out.println("\n===== REGISTER STUDENT =====");

                        int studentId = readInt(sc, "Enter Student ID: ");

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter Roll Number: ");
                        String roll = sc.nextLine();

                        System.out.print("Enter Branch: ");
                        String branch = sc.nextLine();

                        double cgpa = readDouble(sc, "Enter CGPA: ");

                        Student student = new Student(
                            studentId, name, email, phone,
                            roll, branch, cgpa
                        );

                        boolean studentExists = false;

                        for (Student s : students) {
                            if (s.getId() == studentId) {
                                studentExists = true;
                                break;
                            }
                        }

                        if (studentExists) {
                            System.out.println("Student ID already exists.");
                            break;
                        }

                        students.add(student);

                        int skillCount = readInt(sc, "How many skills? ");

                        for (int i = 0; i < skillCount; i++) {

                            System.out.print("Enter skill: ");
                            String skill = sc.nextLine();

                            student.addSkill(skill);
                            skillManager.addSkill(skill);
                        }

                        System.out.println("Student registered successfully!");

                        break;

                    case 2:

                        System.out.println("\n===== ADD COMPANY =====");

                        int companyId = readInt(sc, "Enter Company ID: ");

                        System.out.print("Enter Company Name: ");
                        String companyName = sc.nextLine();

                        System.out.print("Enter Location: ");
                        String location = sc.nextLine();

                        System.out.print("Enter Website: ");
                        String website = sc.nextLine();

                        boolean companyExists = false;

                        for (Company c : companies) {
                            if (c.getCompanyId() == companyId) {
                                companyExists = true;
                                break;
                            }
                        }

                        if (companyExists) {
                            System.out.println("Company ID already exists.");
                            break;
                        }

                        Company company = new Company(
                            companyId, companyName, location, website
                        );

                        companies.add(company);

                        System.out.println("Company added successfully!");

                        break;

                    case 3:

                        System.out.println("\n===== ADD JOB =====");

                        int jobId = readInt(sc, "Enter Job ID: ");

                        System.out.print("Enter Job Role: ");
                        String role = sc.nextLine();

                        int jobCompanyId =
                            readInt(sc, "Enter Company ID: ");

                        double minimumCgpa =
                            readDouble(sc, "Enter Minimum CGPA: ");

                        System.out.print("Enter Job Description: ");
                        String description = sc.nextLine();

                        Job job = new Job(
                            jobId, role, jobCompanyId,
                            minimumCgpa, description
                        );

                        int requiredCount =
                            readInt(sc, "Number of Required Skills: ");

                        for (int i = 0; i < requiredCount; i++) {

                            System.out.print("Enter Required Skill: ");
                            job.addRequiredSkill(sc.nextLine());
                        }

                        jobService.addJob(job);

                        break;

                    case 4:

                        System.out.println("\n===== AVAILABLE JOBS =====");

                        jobService.displayJobs();

                        break;

                    case 5:

                        System.out.println("\n===== APPLY FOR JOB =====");

                        int applyStudentId =
                            readInt(sc, "Enter Student ID: ");

                        int applyJobId =
                            readInt(sc, "Enter Job ID: ");

                        applicationService.applyForJob(
                            applyStudentId, applyJobId
                        );

                        break;

                    case 6:

                        System.out.println("\n===== APPLICATIONS =====");

                        applicationService.displayApplications();

                        break;

                    case 7:

                        System.out.println("\n===== SCHEDULE INTERVIEW =====");

                        int interviewId =
                            readInt(sc, "Enter Interview ID: ");

                        int applicationId =
                            readInt(sc, "Enter Application ID: ");

                        int round =
                            readInt(sc, "Enter Interview Round: ");

                        System.out.print("Enter Interview Date: ");
                        String date = sc.nextLine();

                        System.out.print("Enter Interview Time: ");
                        String time = sc.nextLine();

                        System.out.print("Enter Mode: ");
                        String mode = sc.nextLine();

                        Interview interview = new Interview(
                            interviewId, applicationId,
                            round, date, time, mode
                        );

                        interviewService.scheduleInterview(interview);

                        break;

                    case 8:

                        System.out.println("\n===== INTERVIEW DETAILS =====");

                        interviewService.displayInterviews();

                        break;

                    case 9:

                        System.out.println("\n===== INTERVIEW RESULT =====");

                        int resultId =
                            readInt(sc, "Enter Result ID: ");

                        int resultInterviewId =
                            readInt(sc, "Enter Interview ID: ");

                        double marks =
                            readDouble(sc, "Enter Marks: ");

                        System.out.print("Enter Feedback: ");
                        String feedback = sc.nextLine();

                        System.out.print("Enter Result: ");
                        String resultStatus = sc.nextLine();

                        InterviewResult interviewResult =
                            new InterviewResult(
                                resultId, resultInterviewId,
                                marks, feedback, resultStatus
                            );

                        interviewResult.displayDetails();

                        break;

                    case 10:

                        System.out.println("\n===== ADD JOB OFFER =====");

                        int offerId =
                            readInt(sc, "Enter Offer ID: ");

                        int offerApplicationId =
                            readInt(sc, "Enter Application ID: ");

                        System.out.print("Enter Company Name: ");
                        String offerCompany = sc.nextLine();

                        System.out.print("Enter Job Role: ");
                        String offerRole = sc.nextLine();

                        double packageAmount =
                            readDouble(sc, "Enter Package in LPA: ");

                        Offer offer = new Offer(
                            offerId, offerApplicationId,
                            offerCompany, offerRole, packageAmount
                        );

                        offerService.addOffer(offer);

                        break;

                    case 11:

                        System.out.println("\n===== JOB OFFERS =====");

                        offerService.displayOffers();

                        break;

                    case 12:

                        System.out.println("\n===== ADD PLACEMENT =====");

                        int placementId =
                            readInt(sc, "Enter Placement ID: ");

                        int placedStudentId =
                            readInt(sc, "Enter Student ID: ");

                        System.out.print("Enter Student Name: ");
                        String placedName = sc.nextLine();

                        System.out.print("Enter Company Name: ");
                        String placedCompany = sc.nextLine();

                        System.out.print("Enter Job Role: ");
                        String placedRole = sc.nextLine();

                        double placedPackage =
                            readDouble(sc, "Enter Package in LPA: ");

                        PlacementRecord record = new PlacementRecord(
                            placementId, placedStudentId,
                            placedName, placedCompany,
                            placedRole, placedPackage
                        );

                        placementService.addPlacement(record);

                        break;

                    case 13:

                        System.out.println("\n===== PLACEMENT RECORDS =====");

                        placementService.displayPlacements();

                        break;

                    case 14:

                        reportService.generateReport();

                        break;

                    case 15:

                        statistics.generateStatistics(placements);

                        break;

                    case 16:

                        sortingService.sortPlacements(placements);

                        sortingService.displaySortedPlacements(placements);

                        break;

                    case 17:

                        fileService.savePlacements(placements);

                        break;

                    case 18:

                        fileService.readPlacements();

                        break;

                    case 19:

                        System.out.println("\n===== APPLICATION QUEUE =====");

                        if (applications.isEmpty()) {
                            System.out.println("No applications available.");
                            break;
                        }

                        for (JobApplication a : applications) {
                            queueService.addApplication(a);
                        }

                        queueService.displayQueue();
                        queueService.processApplication();

                        break;

                    case 20:

                        System.out.println("\n===== STUDENT SKILLS =====");

                        skillManager.displaySkills();

                        break;

                    case 21:

                        System.out.println("\n===== SEARCH STUDENT =====");

                        ArrayList<String> studentNames = new ArrayList<>();

                        for (Student s : students) {
                            studentNames.add(s.getName());
                        }

                        System.out.print("Enter Student Name to Search: ");
                        String searchName = sc.nextLine();

                        GenericSearch<String> search =
                            new GenericSearch<>();

                        int position = search.search(
                            studentNames, searchName
                        );

                        if (position != -1) {
                            System.out.println(
                                "Student found at index: " + position
                            );
                        } else {
                            System.out.println("Student not found.");
                        }

                        break;

                    case 22:

                        System.out.println("\n===== NOTIFICATION =====");

                        System.out.print("Enter Notification Message: ");
                        String message = sc.nextLine();

                        PlacementNotificationThread notification =
                            new PlacementNotificationThread(message);

                        notification.start();

                        notification.join();

                        break;

                    case 23:

                        databaseStudentMenu();

                        break;

                    case 0:

                        System.out.println("\nThank you for using Campus Placement Portal!");

                        running = false;

                        break;

                    default:

                        System.out.println("Invalid choice. Try again.");
                }

            } catch (ValidationException |
                     DuplicateApplicationException |
                     NotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InterruptedException e) {

                System.out.println("Operation interrupted.");

            }
        }

        // Keep System.in open until the application exits.
    
    }

    /** Console submenu that demonstrates JDBC Student CRUD operations. */
    private void databaseStudentMenu() {
        StudentDAO studentDAO = new StudentDAO();
        boolean databaseMenuRunning = true;

        while (databaseMenuRunning) {
            System.out.println("\n===== MYSQL STUDENT MANAGEMENT =====");
            System.out.println("1. Test database connection");
            System.out.println("2. Add student to MySQL");
            System.out.println("3. View all students from MySQL");
            System.out.println("4. Search student by ID");
            System.out.println("5. Update student");
            System.out.println("6. Delete student");
            System.out.println("0. Back to main menu");

            int choice = readInt(sc, "Enter your choice: ");
            try {
                switch (choice) {
                    case 1:
                        if (DatabaseConnection.testConnection()) {
                            System.out.println("MySQL connection successful!");
                        }
                        break;
                    case 2:
                        Student newStudent = readStudentDetails();
                        if (studentDAO.addStudent(newStudent)) {
                            System.out.println("Student inserted into MySQL successfully.");
                        }
                        break;
                    case 3:
                        List<Student> allStudents = studentDAO.getAllStudents();
                        if (allStudents.isEmpty()) {
                            System.out.println("No students found in MySQL.");
                        } else {
                            for (Student student : allStudents) {
                                student.displayDetails();
                            }
                        }
                        break;
                    case 4:
                        int searchId = readInt(sc, "Enter Student ID: ");
                        Student found = studentDAO.findById(searchId);
                        if (found == null) {
                            System.out.println("Student not found.");
                        } else {
                            found.displayDetails();
                        }
                        break;
                    case 5:
                        int updateId = readInt(sc, "Enter Student ID to update: ");
                        Student oldStudent = studentDAO.findById(updateId);
                        if (oldStudent == null) {
                            System.out.println("Student not found.");
                        } else {
                            System.out.println("Enter the updated student details:");
                            Student updatedStudent = readStudentDetailsWithId(updateId);
                            if (studentDAO.updateStudent(updatedStudent)) {
                                System.out.println("Student updated successfully.");
                            }
                        }
                        break;
                    case 6:
                        int deleteId = readInt(sc, "Enter Student ID to delete: ");
                        if (studentDAO.deleteStudent(deleteId)) {
                            System.out.println("Student deleted successfully.");
                        } else {
                            System.out.println("Student not found.");
                        }
                        break;
                    case 0:
                        databaseMenuRunning = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
                System.out.println("Check MySQL Server, schema, credentials and Connector/J setup.");
            }
        }
    }

    private Student readStudentDetails() {
        int id = readInt(sc, "Enter Student ID: ");
        return readStudentDetailsWithId(id);
    }

    private Student readStudentDetailsWithId(int id) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine();
        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();
        double cgpa = readDouble(sc, "Enter CGPA: ");
        return new Student(id, name, email, phone, roll, branch, cgpa);
    }

}
