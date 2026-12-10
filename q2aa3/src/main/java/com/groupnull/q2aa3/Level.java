package com.groupnull.q2aa3;
java.util.ArrayList;

public class Level {
    private boolean unlocked;
    private boolean completed;
    private int days;
    private int maxDays;
    private Character culprit;
    private ArrayList<Scene> Scenelist;

    public Level(boolean unlocked, boolean completed, int maxDays, Character culprit, ArrayList<Scene> scenelist) {
        this.unlocked = unlocked;
        this.completed = completed;
        this.days = 0;
        this.maxDays = maxDays;
        this.culprit = culprit;
        this.Scenelist = scenelist;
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
