package com.example.a27100283_Emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This is the main screen of the EmotiLog app.
 * It's where you can log how you're feeling.
 * From here, you can also go to the summary or detailed log screens.
 */
public class MainActivity extends AppCompatActivity {

    // This list holds all the emotion logs you've made.
    private ArrayList<EmotiLogEntry> logs = new ArrayList<>();

    /**
     * This is the first thing that runs when the app starts.
     * It sets up the screen and all the buttons.
     */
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

        // Get all the buttons from the layout file.
        ImageButton btnHappy = findViewById(R.id.btn_happy);
        ImageButton btnSad = findViewById(R.id.btn_sad);
        ImageButton btnGrateful = findViewById(R.id.btn_grateful);
        ImageButton btnAngry = findViewById(R.id.btn_angry);
        ImageButton btnExcited = findViewById(R.id.btn_excited);
        ImageButton btnTired = findViewById(R.id.btn_tired);
        Button btnViewHistory = findViewById(R.id.btn_view_history);
        Button btnViewDetailedLog = findViewById(R.id.btn_view_detailed_log);

        // Set up what happens when you click the emotion buttons.
        btnHappy.setOnClickListener(v -> logEmotion("Happy", R.drawable.ic_emotion_happy, v));
        btnSad.setOnClickListener(v -> logEmotion("Sad", R.drawable.ic_emotion_sad, v));
        btnGrateful.setOnClickListener(v -> logEmotion("Grateful", R.drawable.ic_emotion_grateful, v));
        btnAngry.setOnClickListener(v -> logEmotion("Angry", R.drawable.ic_emotion_angry, v));
        btnExcited.setOnClickListener(v -> logEmotion("Excited", R.drawable.ic_emotion_excited, v));
        btnTired.setOnClickListener(v -> logEmotion("Tired", R.drawable.ic_emotion_tired, v));

        // When you click "View History", it opens the summary screen.
        btnViewHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            intent.putExtra("logs", logs);
            startActivity(intent);
        });

        // When you click "View Detailed Log", it opens the detailed log screen.
        btnViewDetailedLog.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailedLogActivity.class);
            intent.putExtra("logs", logs);
            startActivity(intent);
        });
    }

    /**
     * This saves a new emotion log.
     * It adds the emotion and the current time to our list of logs.
     * It also shows a little message at the bottom of the screen.
     * @param emotionName The name of the emotion, like "Happy" or "Sad".
     * @param iconResourceId The picture for the emotion.
     * @param view The button that was clicked.
     */
    private void logEmotion(String emotionName, int iconResourceId, View view) {
        logs.add(new EmotiLogEntry(emotionName, System.currentTimeMillis(), iconResourceId));
        Snackbar.make(findViewById(R.id.main), "Logged: " + emotionName, Snackbar.LENGTH_SHORT).show();
        // This makes the button bounce a little when you click it.
        Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce);
        view.startAnimation(bounce);
    }
}
