package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Dialogue {
    protected String ID;
    private String content;
    private Character speaker;
    private Dialogue nextDialogue;
    private ArrayList<Choice> choiceList;

    public Dialogue(String ID, Character speaker, String content) {
        this.ID = "0" + ID;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = null;
        this.choiceList = null;
    }

    public Dialogue(String ID, Character speaker, String content, Dialogue nextDialogue) {
        this.ID = "0" + ID;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = nextDialogue;
        this.choiceList = null;
    }

    public Dialogue(String ID, Character speaker, String content, ArrayList<Choice> choiceList) {
        this.ID = "0" + ID;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = null;
        this.choiceList = choiceList;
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
