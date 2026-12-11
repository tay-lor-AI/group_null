package com.groupnull.q2aa3;

import java.util.ArrayList;

public class Scene {
    private final String ID;
    private ArrayList<Character> characterList;

    public Scene(String ID, ArrayList<Character> characters) {
        this.ID = ID;
        this.characterList = characters;
    }
}
