package com.example.a27100283_Emotilog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        // Retrieve the logs passed from MainActivity
        ArrayList<EmotiLogEntry> logs = (ArrayList<EmotiLogEntry>) getIntent().getSerializableExtra("logs");
        TextView summaryText = findViewById(R.id.summary_text);
        Button btnBack = findViewById(R.id.btn_back);

        if (logs != null && !logs.isEmpty()) {
            // TreeMap keeps dates sorted (e.g., 2026-02-15 before 2026-02-16)
            TreeMap<String, HashMap<String, Integer>> dailyLogs = new TreeMap<>();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

            for (EmotiLogEntry entry : logs) {
                // Convert the long timestamp to a Date string
                String dateKey = sdf.format(new Date(entry.getTimestamp()));

                // If this date isn't in our map yet, add it
                if (!dailyLogs.containsKey(dateKey)) {
                    dailyLogs.put(dateKey, new HashMap<>());
                }

                // Increment the count for this specific emotion on this specific date
                HashMap<String, Integer> dayCounts = dailyLogs.get(dateKey);
                String emotion = entry.getEmotionName();
                dayCounts.put(emotion, dayCounts.getOrDefault(emotion, 0) + 1);
            }

            // Build the summary string
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, HashMap<String, Integer>> dateEntry : dailyLogs.entrySet()) {
                sb.append("--- ").append(dateEntry.getKey()).append(" ---\n");
                
                HashMap<String, Integer> counts = dateEntry.getValue();
                for (Map.Entry<String, Integer> emotionEntry : counts.entrySet()) {
                    sb.append(emotionEntry.getKey()).append(": ")
                      .append(emotionEntry.getValue()).append("\n");
                }
                sb.append("\n"); // Space between days
            }
            
            summaryText.setText(sb.toString());
        } else {
            summaryText.setText("No logs recorded yet.");
        }

        // Back button functionality
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // finish() closes the current activity and returns to the previous one
                finish();
            }
        });
    }
}
