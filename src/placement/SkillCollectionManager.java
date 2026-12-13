
package placement;

import java.util.LinkedHashSet;

public class SkillCollectionManager {

    private LinkedHashSet<String> skills;

    public SkillCollectionManager() {
        skills = new LinkedHashSet<>();
    }

    public void addSkill(String skill) {

        if (skills.add(skill)) {
            System.out.println(skill + " added successfully.");
        } else {
            System.out.println(skill + " already exists.");
        }
    }

    public void displaySkills() {

        System.out.println("\n===== AVAILABLE SKILLS =====");

        for (String skill : skills) {
            System.out.println(skill);
        }
    }
}
