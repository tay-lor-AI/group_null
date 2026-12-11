package com.groupnull.q2aa3;

public class Choice extends Dialogue {
    private final String displayedRepFeedback;
    private final int favorabilityChange;
    private final Topic topicToUnlock;
    private final Scene nextScene;

    public Choice(String id, Character speaker, String content, Scene nextScene, String displayedRepFeedback,
            int favorabilityChange, Topic topicToUnlock) {
        super(id, speaker, content, null);
        this.displayedRepFeedback = displayedRepFeedback;
        this.favorabilityChange = favorabilityChange;
        this.nextScene = nextScene;
        this.topicToUnlock = topicToUnlock;
    }

    // getters

    public String getDisplayedRepFeedback() {
        return displayedRepFeedback;
    }

    public Scene getNextScene() {
        return nextScene;
    }

    // methods

    public Scene choose(Character character) {
        character.adjustFavorability(favorabilityChange);
        if (topicToUnlock != null) {
            topicToUnlock.unlock();
        }
        return this.getNextScene();
    }
}
