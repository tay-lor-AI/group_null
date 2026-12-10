package com.groupnull.q2aa3;
import java.util.ArrayList;

public enum Alignment { HONEST, CHAOTIC, CUNNING }

public class Topic {
    private final String name;
    private Dialogue correspondingDialogue;
    private boolean accessible;
    private String alignment;

    public Topic(String name, Dialogue correspondingDialogue, boolean accessible, String alignment) {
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

    public String getAlignment() {
        return alignment;
    }

    //methods

    public void unlock(){
        accessible = true;
    }

    public boolean aligned(GameCharacter character) {
        return (character.getAlignment() == alignment);
    }
}
