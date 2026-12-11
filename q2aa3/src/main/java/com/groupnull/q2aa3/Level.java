package com.groupnull.q2aa3;

import java.util.ArrayList;
import java.util.Scanner;

public class Level {
    private boolean unlocked;
    private boolean completed;
    private int days;
    private int maxDays;
    private Character culprit;
    private ArrayList<Scene> sceneList;
    private Level nextLevel;

    public Level(boolean unlocked, int maxDays, Character culprit, ArrayList<Scene> sceneList, Level nextLevel) {
        this.unlocked = unlocked;
        this.completed = false;
        this.days = 0;
        this.maxDays = maxDays;
        this.culprit = culprit;
        this.nextLevel = nextLevel;
        this.sceneList = sceneList;
    }

    public Level(boolean unlocked, int maxDays, Character culprit, ArrayList<Scene> sceneList) {
        this(unlocked, maxDays, culprit, sceneList, null);
    }

    // getters

    public Character getCulprit() {
        return culprit;
    }

    public ArrayList<Scene> getScenelist() {
        return sceneList;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public boolean isCompleted() {
        return completed;
    }

    public int getDays() {
        return days;
    }

    public int getMaxDays() {
        return maxDays;
    }

    public Level getNextLevel() {
        return nextLevel;
    }

    // methods

    public String check() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the name of the suspect: ");
        String suspect = scanner.nextLine();
        if (suspect == null) {
            return "Select a suspect first.";
        }
        if (suspect.equals(culprit.getName())) {
            completed = true;
            nextLevel.unlocked = true;
            return "Correct! The culprit is " + culprit.getName() + ".";
        } else {
            return "Incorrect. The culprit is not " + suspect + ".";
        }
    }

    public void advanceNextDay() {
        if (days >= maxDays) {
            System.out.println("You are out of time. Choose a suspect to accuse.");
            this.check();
        } else {
            days++;
            System.out.println("You have advanced to the next day.");
        }
    }
}
