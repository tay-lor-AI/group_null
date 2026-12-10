package com.groupnull.q2aa3;

public class Level {
    private Character culprit;
    private ArrayList<Scene> Scenelist;
    private boolean unlocked;
    private boolean completed;
    private int days;

    public Level(Character culprit, ArrayList<Scene> scenelist, boolean unlocked, boolean completed) {
        this.culprit = culprit;
        this.Scenelist = scenelist;
        this.unlocked = unlocked;
        this.completed = completed;
        this.days = 0;
    }

    // getters
   
    public Character getCulprit() {
        return culprit;
    }

    public ArrayList<Scene> getScenelist() {
        return Scenelist;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public boolean isCompleted() {
        return completed;
    }
    
    // methods

    public String check(Character suspect){
        if (suspect == culprit){
            return "Correct! The culprit is " + culprit.getName() + ".";
        }
        else{
            return "Incorrect. The culprit is not " + suspect.getName() + ".";
        }
    }

    public void advanceNextDay(){
        days++;
    }
}
