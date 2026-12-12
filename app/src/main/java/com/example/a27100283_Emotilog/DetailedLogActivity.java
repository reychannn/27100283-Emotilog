package com.example.a27100283_Emotilog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/**
 * This screen shows a detailed list of all your emotion logs.
 * Each log shows the emotion and the exact time it was recorded.
 * This is different from the summary screen, which groups logs by day.
 */
public class DetailedLogActivity extends AppCompatActivity {

    /**
     * This is the first thing that runs when this screen opens.
     * It gets the logs from the main screen and shows them in a simple list.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detailed_log);

        ListView detailedLogList = findViewById(R.id.detailed_log_list);
        Button btnGoHome = findViewById(R.id.btn_go_home);

        // Get the list of logs that the main screen sent over.
        ArrayList<EmotiLogEntry> logs = (ArrayList<EmotiLogEntry>) getIntent().getSerializableExtra("logs");

        // Only do this if there are actually logs to show.
        if (logs != null) {
            // This adapter helps us show the logs in a list.
            DetailedLogAdapter adapter = new DetailedLogAdapter(this, logs);
            detailedLogList.setAdapter(adapter);
        }

        // This makes the "Go Home" button take you back to the main screen.
        btnGoHome.setOnClickListener(v -> finish());
    }

    /**
     * This is a special helper that takes our list of logs and gets them ready to be shown on the screen.
     * It creates a simple text view for each log, showing the emotion and the time.
     */
    private class DetailedLogAdapter extends ArrayAdapter<EmotiLogEntry> {

        // This is used to format the time, so it looks like "5:24 PM".
        private final SimpleDateFormat sdf = new SimpleDateFormat("h:mm a", Locale.getDefault());

        public DetailedLogAdapter(Context context, ArrayList<EmotiLogEntry> logs) {
            super(context, 0, logs);
        }

        /**
         * This is called for each log in our list.
         * It creates a view (a text box) for the log and fills it with the right information.
         */
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            // Get the log for this spot in the list.
            EmotiLogEntry entry = getItem(position);

            // If we haven't created a text box for this log yet, create one.
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
            }

            // Get the text box and put the emotion and time in it.
            TextView textView = (TextView) convertView;
            if (entry != null) {
                String time = sdf.format(new Date(entry.getTimestamp()));
                textView.setText(String.format("%s - %s", entry.getEmotionName(), time));
            }

            return convertView;
        }
    }
}
