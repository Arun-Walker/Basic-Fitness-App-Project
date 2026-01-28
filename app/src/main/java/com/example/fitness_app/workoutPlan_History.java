package com.example.fitness_app;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class workoutPlan_History extends AppCompatActivity {

    private ListView workoutHistoryListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_plan_history);

        workoutHistoryListView = findViewById(R.id.ListView);
        String UserName = getIntent().getStringExtra("username");
        new FetchWorkoutHistoryTask().execute(UserName);
    }

    private class FetchWorkoutHistoryTask extends AsyncTask<String, Void, List<String>> {

        @Override
        protected List<String> doInBackground(String... params) {
            String username = params[0];
            List<String> workoutHistory = new ArrayList<>();

            try (MongoClient mongoClient = MongoClients.create("mongodb://10.0.2.2:27017")) {
                MongoDatabase database = mongoClient.getDatabase("Routine_Fitness");
                MongoCollection<Document> collection = database.getCollection("workout_plans");

                for (Document doc : collection.find(new Document("username", username))) {
                    Log.d("workoutPlan_History", "Document fetched: " + doc.toJson());

                    List<String> exercises = (List<String>) doc.get("exercises");
                    String fromDate = doc.getString("from_date");
                    String toDate = doc.getString("to_date");

                    if (exercises != null && fromDate != null && toDate != null) {

                        String workoutDetails = "Exercises: " + exercises.toString() +
                                "\nFrom Date: " + fromDate +
                                "\nTo Date: " + toDate;

                        // Add to the list
                        workoutHistory.add(workoutDetails);
                    } else {
                        Log.e("workoutPlan_History", "Null values in document fields.");
                    }
                }

                Log.d("workoutPlan_History", "Workout History Size: " + workoutHistory.size());

            } catch (Exception e) {
                Log.e("workoutPlan_History", "Error connecting to MongoDB: " + e.getMessage());
            }

            return workoutHistory;
        }

        @Override
        protected void onPostExecute(List<String> workoutHistory) {
            if (workoutHistory.isEmpty()) {
                workoutHistory.add("No workout history found for this user.");
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(workoutPlan_History.this,
                    android.R.layout.simple_list_item_1, workoutHistory);
            workoutHistoryListView.setAdapter(adapter);
        }
    }
}
