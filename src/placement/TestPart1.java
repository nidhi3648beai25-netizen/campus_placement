
package placement;

public class TestPart1 {

    public static void main(String[] args) {

        // 1. Creating Student object
        Student s = new Student(
            1, "Rahul Sharma", "rahul@gmail.com",
            "9876543210", "101", "CSE-AIML", 8.5
        );

        s.addSkill("Java");
        s.addSkill("Python");

        System.out.println("===== STUDENT DETAILS =====");
        s.displayDetails();


        // 2. Creating Placement Officer object
        PlacementOfficer p = new PlacementOfficer(
            2, "Amit", "amit@gmail.com",
            "9876500000", "PO101"
        );

        System.out.println("\n===== OFFICER DETAILS =====");
        p.displayDetails();


        // 3. Creating Recruiter object
        Recruiter r = new Recruiter(
            3, "Priya", "priya@gmail.com",
            "9876511111", "HR Manager", 1
        );

        System.out.println("\n===== RECRUITER DETAILS =====");
        r.displayDetails();


        // 4. Creating Company object
        Company c = new Company(
            1, "TCS", "Pune", "www.tcs.com"
        );

        System.out.println("\n===== COMPANY DETAILS =====");
        c.displayDetails();


        // 5. Creating Job object
        Job j = new Job(
            1, "Java Developer", 1, 7.0,
            "Software development role"
        );

        j.addRequiredSkill("Java");
        j.addRequiredSkill("SQL");

        System.out.println("\n===== JOB DETAILS =====");
        j.displayDetails(c.getCompanyName());


        // 6. Creating Skill object
        Skill sk = new Skill("Java", "Intermediate");

        System.out.println("\n===== SKILL DETAILS =====");
        sk.displaySkill();


        // 7. Creating Resume object
        Resume resume = new Resume(
            1, "Computer Science student interested in Java development"
        );

        resume.addSkill("Java");
        resume.addSkill("Python");
        resume.addSkill("SQL");

        System.out.println("\n===== RESUME DETAILS =====");
        resume.displayResume();


        System.out.println("\nAll Part 1 classes tested successfully!");
    }
}
