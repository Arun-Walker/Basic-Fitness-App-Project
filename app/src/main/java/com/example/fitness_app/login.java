package com.example.fitness_app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

@SuppressWarnings("all")


public class login extends AppCompatActivity {

    private EditText usernameField, passwordField;
    private Button loginButton;
    private Button signUp;
    private MongoClient mongoClient;
    private String Username,Password,Email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        usernameField = findViewById(R.id.login_username);
        passwordField = findViewById(R.id.login_password);
        loginButton = findViewById(R.id.login_button);
        signUp = findViewById(R.id.signin_btn);

        // Initialize MongoDB connection
        mongoClient = MongoClients.create("mongodb://10.0.2.2:27017"); // Adjust if needed

        // Set up login button click listener
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Username = usernameField.getText().toString().trim();
                Password = passwordField.getText().toString().trim();

                if (Username.isEmpty() || Password.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter both username and password.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Attempt to log in with the provided credentials
                performLogin(Username, Password);
            }
        });

        // Redirect to sign-up activity if needed
        signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(login.this, sign_in.class);
                startActivity(intent);
            }
        });
    }

    private void performLogin(String username, String password) {
        new AsyncTask<String, Void, Boolean>() {
            @Override
            protected Boolean doInBackground(String... params) {
                try {
                    MongoDatabase database = mongoClient.getDatabase("Routine_Fitness");
                    MongoCollection<Document> collection = database.getCollection("users");

                    Document doc = collection.find(new Document("username", username)).first();
                    Email = doc.getString("email");

                    Document query = new Document("username", params[0]).append("password", params[1]);
                    Document userDoc = collection.find(query).first();

                    return userDoc != null;
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }

            @Override
            protected void onPostExecute(Boolean result) {
                if (result) {
                    Toast.makeText(getApplicationContext(), "Login successful!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(login.this,MainActivity.class);
                    intent.putExtra("username",Username);
                    intent.putExtra("email",Email);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Invalid username or password.", Toast.LENGTH_SHORT).show();
                }
            }
        }.execute(username, password); // Execute AsyncTask with username and password
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
