package entity;

public class Skill {
    private String name;
    private int proficiency;

    public Skill(String name, int proficiency) {
        this.name = name;
        this.proficiency = proficiency;
    }

    public String getName() {
        return name;
    }

    public int getProficiency() {
        return proficiency;
    }

    @Override
    public String toString() {
        return name + ":" + proficiency;
    }
}