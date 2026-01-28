package com.example.fitness_app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.navigation.NavigationView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    private Runnable quoteRunnable;
    private String[] quotesArray = {
            "\"Be Humble. Be Hungry. And always be the hardest worker in the room.\" – Dwayne ‘The Rock’ Johnson",
            "\"We are what we repeatedly do. Excellence then is not an act but a habit.\" – Aristotle",
            "\"The body achieves what the mind believes.\" – Napoleon Hill",
            "\"If you don’t find the time, if you don’t do the work, you don’t get the results.\" – Arnold Schwarzenegger",
            "\"Don’t dream of winning. Train for it!\" – Mo Farah",
            "\"Great things come from hard work and perseverance. No excuses.\" – Kobe Bryant",
            "\"Don’t be afraid of failure. This is the way to succeed.\" – LeBron James",
            "\"If it doesn’t challenge you, it doesn’t change you.\" – Fred DeVito",
            "\"Every champion was once a contender who refused to give up.\" – Rock Balboa",
            "\"Keep working even when no one is watching.\" – Alex Morgan"
    };

    private DrawerLayout drawerLayout;
    String UserName = "Guest";
    String UserEmail = "guest000@gmail.com";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UserName = getIntent().getStringExtra("username");
        UserEmail = getIntent().getStringExtra("email");

        TextView disp_userName = findViewById(R.id.nametxt);
        disp_userName.setText(UserName);

        initializeQuoteRotation();

        Button exercise_btn = findViewById(R.id.exercise_btn);
        exercise_btn.setOnClickListener(view -> loadFragment(new exercise_frame()));

        Button diet_btn = findViewById(R.id.diet_btn);
        diet_btn.setOnClickListener(view -> loadFragment(new diets_frame()));

        enableEdgeToEdgeDisplay();

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);

        navigationView.setNavigationItemSelectedListener(this::onNavigationItemSelected);

        findViewById(R.id.nav_icon).setOnClickListener(v -> drawerLayout.open());

        View headerView = navigationView.getHeaderView(0); // Get the first header (0-indexed)
        TextView usernameTextView = headerView.findViewById(R.id.username); // TextView for username
        TextView emailTextView = headerView.findViewById(R.id.useremail); // TextView for email

        usernameTextView.setText(UserName);
        emailTextView.setText(UserEmail);
    }

    private void initializeQuoteRotation() {
        TextView quotesView = findViewById(R.id.motive_quotes);
        Random rand = new Random();

        // Quote rotation runnable
        quoteRunnable = new Runnable() {
            @Override
            public void run() {
                int randomIndex = rand.nextInt(quotesArray.length);
                quotesView.setText(quotesArray[randomIndex]);
                handler.postDelayed(this, 6000); // Rotate every 6 seconds
            }
        };
        handler.post(quoteRunnable); // Start quote rotation
    }


    // Fragment loading helper method
    private void loadFragment(androidx.fragment.app.Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.icon_view, fragment);
        fragmentTransaction.commit();
    }

    // Edge-to-edge display method
    private void enableEdgeToEdgeDisplay() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (view, insets) -> {
            view.setPadding(insets.getInsets(WindowInsetsCompat.Type.systemBars()).left,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).top,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).right,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom);
            return insets;
        });
    }

    // Handle navigation item clicks
    private boolean onNavigationItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.nav_home) {

        }else if (item.getItemId() == R.id.nav_profile) {
            Intent intent = new Intent(MainActivity.this, profile_activity.class);
            intent.putExtra("username",UserName);
            intent.putExtra("email",UserEmail);
            startActivity(intent);
        } else if (item.getItemId() == R.id.nav_plans) {
            Intent intent = new Intent(MainActivity.this, workoutPlan_activity.class);
            intent.putExtra("username",UserName);
            startActivity(intent);
        } else if (item.getItemId() == R.id.nav_plansHistory) {
            Intent intent = new Intent(MainActivity.this, workoutPlan_History.class);
            intent.putExtra("username",UserName);
            startActivity(intent);
        }else if (item.getItemId() == R.id.nav_tips) {
            Intent intent = new Intent(MainActivity.this, healthTips_activity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.nav_bmi) {
            Intent intent = new Intent(MainActivity.this, bmiCalculator_activity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.nav_terms) {
            Intent intent = new Intent(MainActivity.this, terms_activity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.nav_rateus) {
            Intent intent = new Intent(MainActivity.this, rateUs_activity.class);
            startActivity(intent);
        } else {
            return false;
        }
        drawerLayout.close();
        return true;
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(quoteRunnable);
    }
}
