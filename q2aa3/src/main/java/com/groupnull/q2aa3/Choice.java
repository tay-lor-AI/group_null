package com.groupnull.q2aa3;

public class Choice extends Dialogue{
    private ArrayList<String> decision;
    private ArrayList<String> displayedRep;
    private ArrayList<Dialogue> correspondingDialogues;

    public Choice(ArrayList<String> decision, ArrayList<String> displayedRep, ArrayList<Dialogue> correspondingDialogues) {
        this.decision = decision;
        this.displayedRep = displayedRep;
        this.correspondingDialogues = correspondingDialogues;
    }

    // getters

    public ArrayList<String> getDecision() {
        return decision;
    }

    public ArrayList<String> getDisplayedRep() {
        return displayedRep;
    }

    public ArrayList<Dialogue> getCorrespondingDialogues() {
        return correspondingDialogues;
    }

    // methods

    public Dialogue choose(int index){
        return correspondingDialogues.get(index);
    }
    
}
