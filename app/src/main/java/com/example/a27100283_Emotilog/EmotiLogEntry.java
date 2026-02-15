package com.example.a27100283_Emotilog;

import java.io.Serializable;

public class EmotiLogEntry implements Serializable {
    private String emotionName;
    private long timestamp;
    private int iconResourceId;

    public EmotiLogEntry(String emotionName, long timestamp, int iconResourceId) {
        this.emotionName = emotionName;
        this.timestamp = timestamp;
        this.iconResourceId = iconResourceId;
    }

    public String getEmotionName() {
        return emotionName;
    }

    public void setEmotionName(String emotionName) {
        this.emotionName = emotionName;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getIconResourceId() {
        return iconResourceId;
    }

    public void setIconResourceId(int iconResourceId) {
        this.iconResourceId = iconResourceId;
    }
}
