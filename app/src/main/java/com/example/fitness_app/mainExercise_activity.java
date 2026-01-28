package com.example.fitness_app;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class mainExercise_activity extends AppCompatActivity {

    private long startTime = 0;
    private long timeInMillis = 0;
    private Handler handler = new Handler();
    private boolean isTimerRunning = false;
    private TextView timerTextView;
    private Button timerButton,resetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_exercise_activity);

        // Timer components
        timerTextView = findViewById(R.id.timerTextView);
        timerButton = findViewById(R.id.timerButton);
        resetButton = findViewById(R.id.resetButton);

        // Start/Stop button logic for the timer
        timerButton.setOnClickListener(v -> {
            if (isTimerRunning) {
                stopTimer();
            } else {
                startTimer();
            }
        });
        resetButton.setOnClickListener(v -> resetTimer());
        // Exercise components
        int exerciseImage = getIntent().getIntExtra("exerciseImage", R.drawable.ic_launcher_background);
        String exerciseDescription = getIntent().getStringExtra("exerciseDescription");

        // Set the image and description for the exercise
        ImageView exerciseImageView = findViewById(R.id.exerciseImageView);
        exerciseImageView.setImageResource(exerciseImage);

        TextView exerciseDescriptionTextView = findViewById(R.id.exerciseDescriptionTextView);
        exerciseDescriptionTextView.setText(exerciseDescription);
    }

    private void startTimer() {
        startTime = SystemClock.elapsedRealtime() - timeInMillis;
        handler.postDelayed(updateTimerRunnable, 0);
        timerButton.setText("Stop");
        isTimerRunning = true;
    }

    private void stopTimer() {
        handler.removeCallbacks(updateTimerRunnable);
        timerButton.setText("Start");
        isTimerRunning = false;
    }

    private void resetTimer() {
        stopTimer(); // Stop the timer before resetting
        timeInMillis = 0;
        timerTextView.setText("00:00");
        timerButton.setText("Start"); // Reset button text to "Start"
    }

    private Runnable updateTimerRunnable = new Runnable() {
        @Override
        public void run() {
            timeInMillis = SystemClock.elapsedRealtime() - startTime;
            int seconds = (int) (timeInMillis / 1000);
            int minutes = seconds / 60;
            seconds = seconds % 60;
            timerTextView.setText(String.format("%02d:%02d", minutes, seconds));
            handler.postDelayed(this, 1000);
        }
    };
}


