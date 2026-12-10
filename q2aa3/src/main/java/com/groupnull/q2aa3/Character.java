package com.groupnull.q2aa3;

import java.util.ArrayList;
import java.util.List;

public enum Alignment { HONEST, CHAOTIC, CUNNING }

public class Character {
    public static final int minFavorability = -20;
    public static final int maxFavorability = 20;

    private final String name;
    private final Alignment alignment;
    private int favorability;
    private final List<Topic> discussionPoints = new ArrayList<>();
    // sprites: add later

    public Character(String name, Alignment alignment) {
        this(name, alignment, 0);
    }

    public Character(String name, Alignment alignment, int favorability) {
        this.name = name;
        this.alignment = alignment;
        this.favorability = clamp(favorability);
    }

    // getters & setters

    public String getName() { 
        return name; 
    }

    public Alignment getAlignment() { 
        return alignment; 
    }

    public int getFavorability() { 
        return favorability; 
    }

    public List<Topic> getDiscussionPoints() { 
        return discussionPoints; 
    }

    public void addTopic(Topic topic) { 
        discussionPoints.add(topic); 
    }

    //methods

    public void adjustFavorability(int change) {
        favorability = clamp(favorability + change);
    }

    public Dialogue discuss(Topic topic) {
        if (discussionPoints.contains(topic) && topic.isAccessible()) {
            return topic.getCorrespondingDialogue();
        }
        return null;
    }

    private static int clamp(int value) {
        return Math.max(MIN_FAVORABILITY, Math.min(MAX_FAVORABILITY, value));
    }
}