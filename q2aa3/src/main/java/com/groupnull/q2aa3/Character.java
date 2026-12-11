package com.groupnull.q2aa3;

import java.util.ArrayList;
import java.awt.Image;

public class Character {
    private final String name;
    private final Alignment alignment;
    private int favorability;
    private final ArrayList<Topic> topicList = new ArrayList<>();
    private ArrayList<Image> sprites = new ArrayList<>(); // not currently used

    public Character(String name, Alignment alignment) {
        this(name, alignment, 0);
    }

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

    public ArrayList<Topic> getTopicList() {
        return topicList;
    }

    public ArrayList<Image> getSprites() {
        return sprites;
    }

    // methods

    public void addTopic(Topic topic) {
        topicList.add(topic);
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

    public void display(int spriteNumber) {
        if (spriteNumber >= 0 && spriteNumber < sprites.size()) {
            System.out.println(name + " displays sprite " + spriteNumber);
            // have not figured out how to display images in console, so this is just a placeholder for now
        } else {
            System.out.println(name + " has no sprite to display.");
        }
    }
}
