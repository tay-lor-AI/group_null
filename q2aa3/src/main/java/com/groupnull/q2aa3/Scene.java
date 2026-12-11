package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Scene {
    private final String id;
    private final ArrayList<Character> characterList;
    private final ArrayList<Dialogue> dialogueList;
    protected static Dialogue current = null;

    public Scene(String id, ArrayList<Character> characters, ArrayList<Dialogue> dialogue) {
        this.id = id;
        this.characterList = characters;
        this.dialogueList = dialogue;
    }

    public String getID() {
        return id;
    }

    public ArrayList<Character> getCharacterList() {
        return characterList;
    }

    public ArrayList<Dialogue> getDialogueList() {
        return dialogueList;
    }

    public void show(Dialogue dialogue) {
        dialogue.getSpeaker().display(0);
        dialogue.display();
    }

    public void start() {
        if (dialogueList.isEmpty()) {
            return;
        }
        show(dialogueList.get(0));
    }

    public void end() {
        current = null;
        System.out.println("Scene ends, sprite is removed and the current displayed dialogue.");
    }
}
