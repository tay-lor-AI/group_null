package com.groupnull.q2aa3;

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
        System.out.println("You chose: " + this.getContent());
        System.out.println(displayedRep);
        return this.getNextDialouge();
    }

    public void repAdjustment() {

    }
}
