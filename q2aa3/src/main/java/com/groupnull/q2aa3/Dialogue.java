package com.groupnull.q2aa3;

public class Dialogue {
    private String ID, content;
    private Character speaker;
    private Dialogue nextDialogue;

    public Dialogue(String ID, Character speaker, String content) {
        this.ID = ID;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = null;
    }

    public Dialogue(String ID, Character speaker, String content, Dialogue nextDialogue) {
        this.ID = ID;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = nextDialogue;
    }

    // getters
    public String getID() {
        return ID;
    }

    public String getContent() {
        return content;
    }

    public Character getSpeaker() {
        return speaker;
    }

    public Dialogue getNextDialouge() {
        return nextDialogue;
    }

    // method
    public void display() {
        System.out.println(content);
        if (nextDialogue != null) {
            nextDialogue.display();
        }
    }
}
