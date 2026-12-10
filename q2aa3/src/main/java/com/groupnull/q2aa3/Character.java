package com.groupnull.q2aa3;

public class Character {
    private String name, alignment;
    private int favorability;
    // wait for topic to be added

    public Character(String name, String alignment) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = 0;
    }

    // if favorability must be defined
    public Character(String name, String alignment, int favorability) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = favorability;
    }

    // getters
    public String getName() {
        return name;
    }

    public String getAlignment() {
        return alignment;
    }

    public int getFavorability() {
        return favorability;
    }
}
