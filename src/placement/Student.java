package placement;


import java.util.ArrayList;

public class Student extends Person {

    private String rollNumber;
    private String branch;
    private double cgpa;

    private ArrayList<String> skills;

    public Student(int id, String name, String email, String phone,
                   String rollNumber, String branch, double cgpa) {

        super(id, name, email, phone);

        this.rollNumber = rollNumber;
        this.branch = branch;
        this.cgpa = cgpa;

        skills = new ArrayList<>();
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getBranch() {
        return branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    public ArrayList<String> getSkills() {
        return skills;
    }

    public void addSkill(String skill) {
        skills.add(skill);
    }

    @Override
    public void displayDetails() {

        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Email: " + email);
        System.out.println("Skills: " + skills);
    }
}
