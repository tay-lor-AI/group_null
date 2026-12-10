package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Choice extends Dialogue {
    private int displayedRep;

    public Choice(String ID, Character speaker, String content, Dialogue nextDialogue, int displayedRep) {
        super(ID, speaker, content, nextDialogue);
        this.ID = "1" + ID;
        this.displayedRep = displayedRep;
    }

    // getters

    public int getDisplayedRep() {
        return displayedRep;
    }

    // methods

    public Dialogue choose() {
        System.out.println("You chose: " + getContent());
        System.out.println(displayedRep);
        return getNextDialouge();
    }

    public void repAdjustment() {

    }
}
