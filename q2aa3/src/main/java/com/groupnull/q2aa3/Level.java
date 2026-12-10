package com.groupnull.q2aa3;

public class Level {
    private Character culprit;
    private ArrayList<Scene> Scenelist;
    private boolean unlocked;
    private boolean completed;

    public Level(Character culprit, ArrayList<Scene> scenelist, boolean unlocked, boolean completed) {
        this.culprit = culprit;
        this.Scenelist = scenelist;
        this.unlocked = unlocked;
        this.completed = completed;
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
}
