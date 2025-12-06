package com.example.model;

import java.util.Objects;

public class Skill {
    private String skillName;
    private int rating;

    public Skill() {}

    public Skill(String skillName, int rating) {
        this.skillName = skillName;
        this.rating = rating;
    }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Skill)) return false;
        Skill skill = (Skill) o;
        return rating == skill.rating && Objects.equals(skillName, skill.skillName);
    }

    @Override
    public int hashCode() { return Objects.hash(skillName, rating); }

    @Override
    public String toString() {
        return "Skill{" + "skillName='" + skillName + '\'' + ", rating=" + rating + '}';
    }
}
