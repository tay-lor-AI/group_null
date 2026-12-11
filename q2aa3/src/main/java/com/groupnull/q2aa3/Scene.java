package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Scene {
    private final String ID;
    private ArrayList<Character> characterList;
    private ArrayList<Dialogue> dialogueList;
    protected static Dialogue current = null;

    public Scene(String ID, ArrayList<Character> characters, ArrayList<Dialogue> dialogue) {
        this.ID = ID;
        this.characterList = characters;
        this.dialogueList = dialogue;
    }

    public String getID() {
        return ID;
    }

    public ArrayList<Character> getCharacterList() {
        return characterList;
    }

    public ArrayList<Dialogue> getDialogueList() {
        return dialogueList;
    }

    public void start() {
        dialogueList.get(0).display();
        dialogueList.get(0).getSpeaker().display(0);
    }

    public void end() {
        current = null;
        System.out.println("Scene ends, sprite is removed and the current displayed ");
    }
}
