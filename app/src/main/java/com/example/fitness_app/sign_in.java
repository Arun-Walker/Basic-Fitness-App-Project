package com.example.fitness_app;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;

public class sign_in extends AppCompatActivity {

    private static final String TAG = "MongoDBExample";
    private static final String CONNECTION_STRING = "mongodb://10.0.2.2:27017";
    private Button signInButton;
    private ImageView backbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signin_activity);


        backbtn = findViewById(R.id.backbtn);
        signInButton = findViewById(R.id.sign_in_button);

        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(sign_in.this, login.class);
                startActivity(intent);
            }
        });

        signInButton.setOnClickListener(v -> {
            String username = ((EditText) findViewById(R.id.username)).getText().toString();
            String email = ((EditText) findViewById(R.id.email)).getText().toString();
            String password = ((EditText) findViewById(R.id.password)).getText().toString();
            String confirmPassword = ((EditText) findViewById(R.id.confirm_password)).getText().toString();

            // Validate the password and confirm password
            if (password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Password and Confirm Password must not be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(getApplicationContext(), "Password and Confirm Password do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6 || password.length() > 8) {
                Toast.makeText(getApplicationContext(), "Password must be between 6 and 8 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            // Execute the AsyncTask with user inputs
            new MongoDBTask().execute(username, email, password);
        });
    }

    private class MongoDBTask extends AsyncTask<String, Void, Boolean> {
        @Override
        protected Boolean doInBackground(String... params) {
            MongoClient mongoClient = null;
            try {
                mongoClient = MongoClients.create(CONNECTION_STRING); // Ensure this points to your MongoDB server
                MongoDatabase database = mongoClient.getDatabase("Routine_Fitness");
                MongoCollection<Document> collection = database.getCollection("users");

                // Create a document to store the user's information
                Document user = new Document("username", params[0])
                        .append("email", params[1])
                        .append("password", params[2]);

                // Insert the document into MongoDB
                collection.insertOne(user);
                Log.d(TAG, "User inserted successfully: " + params[0]);
                return true;
            } catch (Exception e) {
                Log.e(TAG, "Error inserting user: " + e.getMessage(), e); // Print detailed error message
                return false;
            } finally {
                if (mongoClient != null) {
                    mongoClient.close();  // Ensure proper resource cleanup
                }
            }
        }

        @Override
        protected void onPostExecute(Boolean success) {
            super.onPostExecute(success);
            if (success) {
                // Navigate to login activity after successful database operation
                Intent intent = new Intent(sign_in.this, login.class);
                startActivity(intent);
                Toast.makeText(getApplicationContext(), "Now Login", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getApplicationContext(), "Error while saving data", Toast.LENGTH_LONG).show();
            }
        }
    }
}

