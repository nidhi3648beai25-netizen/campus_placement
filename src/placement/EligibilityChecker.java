
package placement;

public class EligibilityChecker {

    public boolean isEligible(Student student, Job job) {

        if (student == null || job == null) {
            return false;
        }

        // Checking CGPA
        if (student.getCgpa() < job.getMinimumCgpa()) {
            return false;
        }

        // Checking required skills
        for (String required : job.getRequiredSkills()) {

            boolean found = false;

            for (String skill : student.getSkills()) {

                if (skill.equalsIgnoreCase(required)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }
        }

        return true;
    }

    public String getReason(Student student, Job job) {

        if (student.getCgpa() < job.getMinimumCgpa()) {
            return "Minimum CGPA requirement not satisfied.";
        }

        return "Required skills are missing.";
    }
}
