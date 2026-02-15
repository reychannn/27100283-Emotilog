package com.example.a27100283_Emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<EmotiLogEntry> logs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageButton btnVerySatisfied = findViewById(R.id.btn_very_satisfied);
        ImageButton btnSatisfied = findViewById(R.id.btn_satisfied);
        ImageButton btnNeutral = findViewById(R.id.btn_neutral);
        ImageButton btnDissatisfied = findViewById(R.id.btn_dissatisfied);
        ImageButton btnVeryDissatisfied = findViewById(R.id.btn_very_dissatisfied);
        Button btnViewHistory = findViewById(R.id.btn_view_history);

        btnVerySatisfied.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Very Satisfied", R.drawable.ic_sentiment_very_satisfied);
            }
        });

        btnSatisfied.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Satisfied", R.drawable.ic_sentiment_satisfied);
            }
        });

        btnNeutral.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Neutral", R.drawable.ic_sentiment_neutral);
            }
        });

        btnDissatisfied.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Dissatisfied", R.drawable.ic_sentiment_dissatisfied);
            }
        });

        btnVeryDissatisfied.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Very Dissatisfied", R.drawable.ic_sentiment_very_dissatisfied);
            }
        });

        btnViewHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                intent.putExtra("logs", (Serializable) logs);
                startActivity(intent);
            }
        });
    }

    private void logEmotion(String emotionName, int iconResourceId) {
        logs.add(new EmotiLogEntry(emotionName, System.currentTimeMillis(), iconResourceId));
        Toast.makeText(this, "Logged: " + emotionName, Toast.LENGTH_SHORT).show();
    }
}
