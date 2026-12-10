package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Topic {
    private Dialogue correspondingDialogue;
    private boolean accessible;
    private String alignment;

    public Topic(Dialogue correspondingDialogue, boolean accessible, String alignment) {
        this.correspondingDialogue = correspondingDialogue;
        this.accessible = accessible;
        this.alignment = alignment;
    }

    // getters

    public Dialogue getCorrespondingDialogue() {
        return correspondingDialogue;
    }

    public boolean isAccessible() {
        return accessible;
    }

    public String getAlignment() {
        return alignment;
    }

    // methods

    public void unlock() {
        accessible = true;
    }

    public boolean aligned(Character character) {
        if (character.getAlignment().equals(alignment)) {
            return true;
        }
        return false;
    }
}
