package com.example.fitness_app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class healthTips_activity extends AppCompatActivity {

    private ListView listViewYouTubeLinks;

    private String[] youtubeLinks = {
            "https://youtu.be/xNoanoQ5syY?si=M8zV-U2z2NdWO1nQ",
            "https://youtu.be/eMjyvIQbn9M?si=e1TZdZDCnqhxt6SP",
            "https://youtu.be/wIynl3at0Rs?si=5foXA5VndfoVFVwP",
            "https://youtu.be/v8CRs_JK_HA?si=iu-Ww_2vWLqG0QJ3",
            "https://youtu.be/PM8kiHcAD7Q?si=hGQ4ZMOWRUm9_Cg4"
    };

    private String[] videoTitles = {
            "Healthy Eating Diets",
            "Importance of Hydration",
            "Best Exercises for Beginners",
            "Stress Management Techniques",
            "Getting Quality Sleep"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.health_tips_activity);

        listViewYouTubeLinks = findViewById(R.id.listViewYouTubeLinks);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, videoTitles);
        listViewYouTubeLinks.setAdapter(adapter);

        // Set click listener for the ListView items to open YouTube links
        listViewYouTubeLinks.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String url = youtubeLinks[position];
                openYouTubeLink(url);
            }
        });
    }

    private void openYouTubeLink(String url) {
        try {
            // Attempt to open in the YouTube app
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            intent.setPackage("com.google.android.youtube");
            startActivity(intent);
        } catch (Exception e) {
            // If YouTube app is not available, open in a web browser
            Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(webIntent);
        }
    }

}
