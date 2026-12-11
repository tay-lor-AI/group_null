package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Character {
    private final String name;
    private final Alignment alignment;
    private int favorability;
    private final ArrayList<Topic> discussionPoints = new ArrayList<>();

    public Character(String name, Alignment alignment) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = 0;
    }

    // if favorability must be defined
    public Character(String name, Alignment alignment, int favorability) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = favorability;
    }

    // getters
    public String getName() {
        return name;
    }

    public Alignment getAlignment() {
        return alignment;
    }

    public int getFavorability() {
        return favorability;
    }

    public ArrayList<Topic> getDiscussionPoints() {
        return discussionPoints;
    }

    // methods

    public void addTopic(Topic topic) {
        discussionPoints.add(topic);
    }

    public void adjustFavorability(int change) {
        favorability += change;
    }

    public Dialogue discuss(Topic topic) {
        if (discussionPoints.contains(topic) && topic.isAccessible()) {
            return topic.getCorrespondingDialogue();
        }
        return null;
    }
}
