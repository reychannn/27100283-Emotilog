package com.example.a27100283_Emotilog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/**
 * This screen shows a summary of your emotion logs.
 * It groups all your logs by day, so you can see how you felt on different days.
 */
public class SummaryActivity extends AppCompatActivity {

    /**
     * This is the first thing that runs when this screen opens.
     * It gets the logs from the main screen and shows them in groups by day.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        // Get the list of logs that the main screen sent over.
        ArrayList<EmotiLogEntry> logs = (ArrayList<EmotiLogEntry>) getIntent().getSerializableExtra("logs");
        LinearLayout container = findViewById(R.id.summary_container);
        Button btnGoHome = findViewById(R.id.btn_go_home);

        // Only do this if there are actually logs to show.
        if (logs != null && !logs.isEmpty()) {
            // Group all the logs by the day they were created.
            TreeMap<String, HashMap<String, Integer>> dailyLogs = groupLogsByDay(logs);

            // For each day, create a box to show the summary.
            for (Map.Entry<String, HashMap<String, Integer>> dayEntry : dailyLogs.entrySet()) {
                addDayBox(container, dayEntry.getKey(), dayEntry.getValue());
            }
        }

        // This makes the "Go Home" button take you back to the main screen.
        btnGoHome.setOnClickListener(v -> finish());
    }

    /**
     * This creates a nice-looking box for a single day's summary.
     * The box shows the date, a list of emotions and how many times you logged them, and the total for the day.
     * @param container The layout to add the new box to.
     * @param date The date for this summary, like "October 26, 2023".
     * @param counts A list of emotions and how many times each was logged on this day.
     */
    private void addDayBox(LinearLayout container, String date, HashMap<String, Integer> counts) {
        // This is the box that holds everything for one day.
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackgroundResource(R.drawable.box_background);

        // Set how the box looks, like its size and spacing.
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, 32);
        box.setLayoutParams(params);
        box.setPadding(32, 32, 32, 32);

        // Show the date at the top of the box.
        TextView dateView = new TextView(this);
        dateView.setText(date);
        dateView.setTextSize(18f);
        dateView.setTypeface(null, android.graphics.Typeface.BOLD);
        box.addView(dateView);

        // Build the text that shows the counts for each emotion.
        StringBuilder sb = new StringBuilder();
        int total = 0;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            total += entry.getValue();
        }

        // Add the emotion counts to the box.
        TextView countsView = new TextView(this);
        countsView.setText(sb.toString());
        countsView.setPadding(0, 8, 0, 0);
        box.addView(countsView);

        // Add a little line to separate the counts from the total.
        View separator = new View(this);
        LinearLayout.LayoutParams separatorParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 2);
        separatorParams.setMargins(0, 16, 0, 16);
        separator.setLayoutParams(separatorParams);
        separator.setBackgroundColor(0xFFCCCCCC);
        box.addView(separator);

        // Show the total number of entries for the day.
        TextView totalView = new TextView(this);
        totalView.setText("Total Entries: " + total);
        totalView.setTextSize(16f);
        totalView.setTypeface(null, android.graphics.Typeface.BOLD);
        box.addView(totalView);

        // Add the new box to the screen.
        container.addView(box);
    }

    /**
     * This takes all your logs and groups them together by day.
     * It uses a TreeMap so the days are always sorted, with the oldest first.
     * @param logs The full list of all your emotion logs.
     * @return A sorted map where the keys are dates and the values are summaries for that day.
     */
    private TreeMap<String, HashMap<String, Integer>> groupLogsByDay(ArrayList<EmotiLogEntry> logs) {
        TreeMap<String, HashMap<String, Integer>> dailyLogs = new TreeMap<>();
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());

        for (EmotiLogEntry entry : logs) {
            String dateKey = sdf.format(new Date(entry.getTimestamp()));
            // If we haven't seen this day before, create a new spot for it.
            if (!dailyLogs.containsKey(dateKey)) {
                dailyLogs.put(dateKey, new HashMap<>());
            }
            // Add one to the count for this emotion on this day.
            String emotion = entry.getEmotionName();
            dailyLogs.get(dateKey).put(emotion, dailyLogs.get(dateKey).getOrDefault(emotion, 0) + 1);
        }
        return dailyLogs;
    }
}
