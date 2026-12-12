package com.example.a27100283_Emotilog;

import java.io.Serializable;

/**
 * This is a simple class that holds the information for a single emotion log.
 * It's like a blueprint for an emotion log, telling us what information each log should have.
 * We need to make it "Serializable" so we can pass it between different screens.
 */
public class EmotiLogEntry implements Serializable {
    // The name of the emotion, like "Happy" or "Sad".
    private String emotionName;
    // The exact time the emotion was logged.
    private long timestamp;
    // The picture for the emotion.
    private int iconResourceId;

    /**
     * This creates a new emotion log.
     * @param emotionName The name of the emotion.
     * @param timestamp The time it was logged.
     * @param iconResourceId The picture for the emotion.
     */
    public EmotiLogEntry(String emotionName, long timestamp, int iconResourceId) {
        this.emotionName = emotionName;
        this.timestamp = timestamp;
        this.iconResourceId = iconResourceId;
    }

    /**
     * This gets the name of the emotion.
     * @return The emotion name.
     */
    public String getEmotionName() {
        return emotionName;
    }

    /**
     * This sets the name of the emotion.
     * @param emotionName The new emotion name.
     */
    public void setEmotionName(String emotionName) {
        this.emotionName = emotionName;
    }

    /**
     * This gets the time the emotion was logged.
     * @return The timestamp.
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * This sets the time the emotion was logged.
     * @param timestamp The new timestamp.
     */
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * This gets the picture for the emotion.
     * @return The resource ID for the icon.
     */
    public int getIconResourceId() {
        return iconResourceId;
    }

    /**
     * This sets the picture for the emotion.
     * @param iconResourceId The new resource ID for the icon.
     */
    public void setIconResourceId(int iconResourceId) {
        this.iconResourceId = iconResourceId;
    }
}
