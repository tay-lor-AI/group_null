package com.groupnull.q2aa3;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Character ares = new Character("Ares", Alignment.CHAOTIC);
        Character athena = new Character("Athena", Alignment.LAWFUL);
        Dialogue dialogue2 = new Dialogue("S1D2", ares,
                "HAH! You hide behind your pretencious idea of strategy, as if it is anything compared to true bloodshed.");
        Dialogue dialogue1 = new Dialogue("S1D1", athena, "Your definition of war is as simple as you.", dialogue2);
        Dialogue dialogue3 = new Dialogue("S2D1", ares, "WARFARE IS ALL THERE IS. SHE DARED TO CHALLENGE ME!");
        ArrayList<Character> scene1C = new ArrayList<>(Arrays.asList(ares));
        ArrayList<Character> scene2C = new ArrayList<>(Arrays.asList(ares, athena));
        ArrayList<Dialogue> scene1D = new ArrayList<>(Arrays.asList(dialogue1, dialogue2));
        ArrayList<Dialogue> scene2D = new ArrayList<>(Arrays.asList(dialogue3));
        Scene scene1 = new Scene("Athena_Ares_Argument", scene1C, scene1D);
        Scene scene2 = new Scene("Ares_Reveal", scene2C, scene2D);
        ArrayList<Scene> level1S = new ArrayList<>(Arrays.asList(scene1, scene2));
        Level level1 = new Level(true, 2, ares, level1S);

        // First Level is Selected and Opening Scene is Played (not real rn)
        if (level1.isUnlocked()) {
            for (Scene s : level1.getScenelist()) {
                s.start();
                level1.advanceNextDay();
            }
            level1.advanceNextDay();
        }

    }
}