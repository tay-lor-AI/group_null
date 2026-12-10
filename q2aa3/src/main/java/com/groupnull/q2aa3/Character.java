package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Character {
    private String name, alignment;
    private int favorability;
    private ArrayList<Topic> discussionPoints;

    public Character(String name, String alignment, ArrayList<Topic> discussionPoints) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = 0;
        this.discussionPoints = discussionPoints;
    }

    // if favorability must be defined
    public Character(String name, String alignment, int favorability, ArrayList<Topic> discussionPoints) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = favorability;
        this.discussionPoints = discussionPoints;
    }

    // getters
    public String getName() {
        return name;
    }

    public String getAlignment() {
        return alignment;
    }

    public int getFavorability() {
        return favorability;
    }

    public ArrayList<Topic> getDiscussionPoints() {
        return discussionPoints;
    }

    // discuss method

    public void discuss(Topic topic) {
        if (discussionPoints.contains(topic)) {
            ArrayList<Dialogue> mustPrint = topic.getDialogueList();
            mustPrint[0].display();
        }
    }
}
