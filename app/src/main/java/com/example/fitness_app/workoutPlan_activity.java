package com.example.fitness_app;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;

import java.util.ArrayList;

public class workoutPlan_activity extends AppCompatActivity {

    private CheckBox checkBoxExercise1, checkBoxExercise2, checkBoxExercise3, checkBoxExercise4, checkBoxExercise5;
    private DatePicker datePickerFrom, datePickerTo;
    private Button buttonSubmitPlan;
    private String username;
    private static final String CONNECTION_STRING = "mongodb://10.0.2.2:27017"; // Update this to your MongoDB URI

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_plan_activity);

        // Initialize views
        checkBoxExercise1 = findViewById(R.id.checkBoxExercise1);
        checkBoxExercise2 = findViewById(R.id.checkBoxExercise2);
        checkBoxExercise3 = findViewById(R.id.checkBoxExercise3);
        checkBoxExercise4 = findViewById(R.id.checkBoxExercise4);
        checkBoxExercise5 = findViewById(R.id.checkBoxExercise5);
        datePickerFrom = findViewById(R.id.datePickerFrom);
        datePickerTo = findViewById(R.id.datePickerTo);
        buttonSubmitPlan = findViewById(R.id.buttonSubmitPlan);

        // Get username from previous activity or SharedPreferences
        username = getIntent().getStringExtra("username");

        // Set up the button click listener
        buttonSubmitPlan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitWorkoutPlan();
            }
        });
    }

    private void submitWorkoutPlan() {
        // Get the selected exercises
        ArrayList<String> selectedExercises = new ArrayList<>();
        if (checkBoxExercise1.isChecked()) {
            selectedExercises.add("Push-Ups");
        }
        if (checkBoxExercise2.isChecked()) {
            selectedExercises.add("Squats");
        }
        if (checkBoxExercise3.isChecked()) {
            selectedExercises.add("Lunges");
        }
        if (checkBoxExercise4.isChecked()) {
            selectedExercises.add("Plank");
        }
        if (checkBoxExercise5.isChecked()) {
            selectedExercises.add("Burpees");
        }

        // Check if at least one exercise is selected
        if (selectedExercises.isEmpty()) {
            Toast.makeText(this, "Please select at least one exercise", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get the selected dates
        int fromYear = datePickerFrom.getYear();
        int fromMonth = datePickerFrom.getMonth();
        int fromDay = datePickerFrom.getDayOfMonth();
        int toYear = datePickerTo.getYear();
        int toMonth = datePickerTo.getMonth();
        int toDay = datePickerTo.getDayOfMonth();

        // Create a formatted date range string
        String fromDate = fromDay + "/" + (fromMonth + 1) + "/" + fromYear;
        String toDate = toDay + "/" + (toMonth + 1) + "/" + toYear;

        // Create a new AsyncTask to insert the data into MongoDB
        new SaveWorkoutPlanTask(this).execute(username, selectedExercises, fromDate, toDate); // Pass context here
    }

    // AsyncTask to save the workout plan to MongoDB
    private static class SaveWorkoutPlanTask extends AsyncTask<Object, Void, Boolean> {
        private Context context;

        // Constructor to accept context
        public SaveWorkoutPlanTask(Context context) {
            this.context = context;
        }

        @Override
        protected Boolean doInBackground(Object... params) {
            String username = (String) params[0];
            ArrayList<String> selectedExercises = (ArrayList<String>) params[1];
            String fromDate = (String) params[2];
            String toDate = (String) params[3];

            MongoClient mongoClient = null;
            try {
                mongoClient = MongoClients.create(CONNECTION_STRING);
                MongoDatabase database = mongoClient.getDatabase("Routine_Fitness");
                MongoCollection<Document> collection = database.getCollection("workout_plans");

                // Create a document to store the workout plan data
                Document workoutPlan = new Document("username", username)
                        .append("exercises", selectedExercises)
                        .append("from_date", fromDate)
                        .append("to_date", toDate);

                // Insert the document into MongoDB
                collection.insertOne(workoutPlan);

                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            } finally {
                if (mongoClient != null) {
                    mongoClient.close();
                }
            }
        }

        @Override
        protected void onPostExecute(Boolean success) {
            super.onPostExecute(success);
            if (success) {
                // Use the context passed to show the Toast
                Toast.makeText(context, "Workout Plan saved successfully", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Error saving workout plan", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
