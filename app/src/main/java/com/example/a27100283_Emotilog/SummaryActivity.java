package com.example.a27100283_Emotilog;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        ArrayList<EmotiLogEntry> logs = (ArrayList<EmotiLogEntry>) getIntent().getSerializableExtra("logs");
        TextView summaryText = findViewById(R.id.summary_text);

        if (logs != null) {
            summaryText.setText("Total logs: " + logs.size());
        } else {
            summaryText.setText("No logs found.");
        }
    }
}
