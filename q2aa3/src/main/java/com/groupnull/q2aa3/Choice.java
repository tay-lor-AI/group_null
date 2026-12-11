package com.groupnull.q2aa3;

public class Choice extends Dialogue {
    private final String displayedRepFeedback;
    private final int favorabilityChange;
    private final Topic topicToUnlock;

    public Choice(String id, Character speaker, String content, Dialogue nextDialogue, int displayedRep,
            String displayedRepFeedback, int favorabilityChange, Topic topicToUnlock) {
        super(id, speaker, content, nextDialogue);
        this.id = "1" + id;
        this.displayedRepFeedback = displayedRepFeedback;
        this.favorabilityChange = favorabilityChange;
        this.topicToUnlock = topicToUnlock;
    }

    // getters

    public String getDisplayedRepFeedback() {
        return displayedRepFeedback;
    }

    // methods

    public Dialogue choose(Character character) {
        character.adjustFavorability(favorabilityChange);
        if (topicToUnlock != null) {
            topicToUnlock.unlock();
        }
        return this.getNextDialouge();
    }
}
