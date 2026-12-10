package com.groupnull.q2aa3;

import java.util.ArrayList;
import java.util.List;

public class Dialogue {
    private final String id;
    private final Character speaker;
    private final String content;
    private Dialogue nextDialogue;
    private final List<Choice> choices = new ArrayList<>();

    public Dialogue(String id, Character speaker, String content) {
        this.id = id;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = null;
    }

    public Dialogue(String id, Character speaker, String content, Dialogue nextDialogue) {
        this.id = id;
        this.speaker = speaker;
        this.content = content;
        this.nextDialogue = nextDialogue;
    }

    // getters & setters

    public String getId() { 
        return id; 
    }

    public Character getSpeaker() { 
        return speaker; 
    }

    public String getContent() { 
        return content; 
    }

    public Dialogue getNextDialogue() { 
        return nextDialogue; 
    }

    public void setNextDialogue(Dialogue next) { 
        this.nextDialogue = next; 
    }

    public List<Choice> getChoices() { 
        return choices; 
    }

    public void addChoice(Choice choice) { 
        choices.add(choice); 
    }

    public boolean hasChoices() { 
        return !choices.isEmpty(); 
    }
}