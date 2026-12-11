package com.groupnull.q2aa3;

import java.util.ArrayList;
import java.awt.Image;

public enum Alignment {
    LAWFUL, NEUTRAL, CHAOTIC
}

public class Character {
    private final String name;
    private final Alignment alignment;
    private int favorability;
    private final ArrayList<Topic> topicList = new ArrayList<>();
    private ArrayList<Image> sprites = new ArrayList<>(); // not currently used

    public Character(String name, Alignment alignment) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = 0;
        this.sprites = null;
    }

    // if favorability must be defined
    public Character(String name, Alignment alignment, int favorability) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = favorability;
        this.sprites = null;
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

    public ArrayList<Topic> getTopicList() {
        return topicList;
    }

    // methods

    public void addTopic(Topic topic) {
        topicList.add(topic);
    }

    public void adjustFavorability(int change) {
        favorability += change;
    }

    public Dialogue discuss(Topic topic) {
        if (topicList.contains(topic) && topic.isAccessible()) {
            return topic.getCorrespondingDialogue();
        }
        return null;
    }
}
