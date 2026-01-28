package com.example.fitness_app;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class mainDiets_activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_diets_activity);

        // Get the passed data
        int exerciseImage = getIntent().getIntExtra("dietImage", R.drawable.ic_launcher_background);
        String exerciseDescription = getIntent().getStringExtra("dietDescription");

        // Set the image and description
        ImageView exerciseImageView = findViewById(R.id.exerciseImageView);
        exerciseImageView.setImageResource(exerciseImage);

        TextView exerciseDescriptionTextView = findViewById(R.id.exerciseDescriptionTextView);
        exerciseDescriptionTextView.setText(exerciseDescription);
    }
}

