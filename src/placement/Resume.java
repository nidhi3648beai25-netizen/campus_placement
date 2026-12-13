package placement;
import java.util.ArrayList;

public class Resume {

    private int studentId;
    private String summary;

    private ArrayList<String> skills;

    public Resume(int studentId, String summary) {

        this.studentId = studentId;
        this.summary = summary;

        skills = new ArrayList<>();
    }

    public int getStudentId() {
        return studentId;
    }

    public String getSummary() {
        return summary;
    }

    public void addSkill(String skill) {
        skills.add(skill);
    }

    public void displayResume() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Resume Summary: " + summary);
        System.out.println("Skills: " + skills);
    }
}