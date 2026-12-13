package placement;
public class Skill {

    private String skillName;
    private String level;

    public Skill(String skillName, String level) {

        this.skillName = skillName;
        this.level = level;
    }

    public String getSkillName() {
        return skillName;
    }

    public String getLevel() {
        return level;
    }

    public void displaySkill() {

        System.out.println("Skill: " + skillName);
        System.out.println("Level: " + level);
    }

    @Override
    public String toString() {
        return skillName + " - " + level;
    }
}