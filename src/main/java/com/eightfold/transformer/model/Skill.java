package com.eightfold.transformer.model;

public class Skill {

    private String name;

    // Default constructor is useful when objects are created first and filled later.
    public Skill() {
    }

    public Skill(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Skill{"
                + "name='" + name + '\''
                + '}';
    }
}
