package com.groupnull.q2aa3;

public class Topic {
    private ArrayList<Dialogue> dialogueList;
    private boolean accessible;
    private String alignment;

    public Topic(ArrayList<Dialogue> dialogueList, boolean accessible, String alignment) {
        this.dialogueList = dialogueList;
        this.accessible = accessible;
        this.alignment = alignment;
    }

    // getters

    public ArrayList<Dialogue> getDialogueList() {
        return dialogueList;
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
}
