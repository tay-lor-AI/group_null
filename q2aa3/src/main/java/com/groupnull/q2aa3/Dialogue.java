package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Dialogue {
    protected String id;
    private final String content;
    private final Character speaker;
    private Dialogue nextDialogue;
    private ArrayList<Choice> choiceList = new ArrayList<>();

    public Dialogue(String id, Character speaker, String content) {
        this.id = "0" + id;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = null;
    }

    public Dialogue(String id, Character speaker, String content, Dialogue nextDialogue) {
        this.id = "0" + id;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = nextDialogue;
    }

    // getters & setters
    public String getID() {
        return id;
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

    public void setNextDialogue(Dialogue nextDialogue) {
        this.nextDialogue = nextDialogue;
    }

    public ArrayList<Choice> getChoiceList() {
        return choiceList;
    }

    public void addChoice(Choice choice) {
        choiceList.add(choice);
    }

    public boolean hasChoices() {
        return !choiceList.isEmpty();
    }

    public void display() {
        Scene.current = this;
        System.out.println(content);
        if (nextDialogue != null) {
            nextDialogue.display();
        }
    }
}
