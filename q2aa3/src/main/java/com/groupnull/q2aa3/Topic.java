package com.groupnull.q2aa3;

import java.util.ArrayList;

public enum Alignment {
    LAWFUL, NEUTRAL, CHAOTIC
}

public class Topic {
    private final String name;
    private final Dialogue correspondingDialogue;
    private boolean accessible;
    private final Alignment alignment;

    public Topic(String name, Dialogue correspondingDialogue, boolean accessible, Alignment alignment) {
        this.name = name;
        this.correspondingDialogue = correspondingDialogue;
        this.accessible = accessible;
        this.alignment = alignment;
    }

    // getters

    public String getName() {
        return name;
    }

    public Dialogue getCorrespondingDialogue() {
        return correspondingDialogue;
    }

    public boolean isAccessible() {
        return accessible;
    }

    public Alignment getAlignment() {
        return alignment;
    }

    // methods

    public void unlock() {
        accessible = true;
    }

    public boolean aligned(Character character) {
        return (character.getAlignment() == alignment);
    }
}
