package Day01_21_11;


import java.util.List;

public class skill {

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getrating() {
        return rating;
    }

    public void setrating(String rating) {
        this.rating = rating;
    }

    private String skillName;

    private String rating;

    @Override
    public String toString() {
        return "skill{" +
                "skillName='" + skillName + '\'' +
                ", rating='" + rating + '\'' +
                '}';
    }

    public skill(){}

    public skill(String skillName, String rating) {
        this.skillName = skillName;
        this.rating = rating;
    }
}
