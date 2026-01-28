package com.example.fitness_app;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class exercise_frame extends Fragment {

    public exercise_frame() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_exercise_frame, container, false);

        // Array of exercise images
        int[] exerciseImages = {
                R.drawable.exercise1,
                R.drawable.exercise2,
                R.drawable.exercise3,
                R.drawable.exercise4,
                R.drawable.exercise5,
                R.drawable.exercise6,
                R.drawable.exercise7,
                R.drawable.exercise8
        };

        // Array of exercise descriptions
        String[] exerciseDescriptions = {
                "Running is a cardiovascular exercise that improves endurance, strengthens muscles, and boosts heart health. It helps in burning calories, aiding weight loss, and reducing stress. Regular running can enhance mental clarity and improve mood by releasing endorphins. It also increases lung capacity and promotes overall fitness. Suitable for all fitness levels, running can be done outdoors or on a treadmill.",
                "Pull-ups are a bodyweight exercise that primarily target the upper body, specifically the back, shoulders, and arms. They involve hanging from a horizontal bar and pulling the body upward until the chin is above the bar. This exercise strengthens the latissimus dorsi, biceps, and forearms. Pull-ups can be performed with various grips (e.g., overhand or underhand) to emphasize different muscles. They are an excellent way to build upper body strength and endurance.",
                "Push-ups are a bodyweight exercise that primarily targets the chest, shoulders, and triceps. They also engage the core, helping to improve stability and strength. To perform a push-up, start in a plank position with your hands placed slightly wider than shoulder-width apart. Lower your body towards the ground by bending your elbows, then push back up to the starting position. This exercise can be modified for different fitness levels by adjusting hand placement.",
                "The plank is a core-strengthening exercise that targets the abdominals, back, shoulders, and glutes. It involves holding a push-up position with the body in a straight line, supported by the forearms and toes. This exercise improves stability, posture, and endurance while engaging multiple muscle groups. It can be modified for beginners by dropping the knees or increased in difficulty with variations like side planks.",
                "A squat is a lower body exercise that primarily targets the quadriceps, hamstrings, and glutes. It involves bending the knees and lowering the hips, as if sitting down, then returning to a standing position. Squats help improve strength, balance, and flexibility, and are essential for functional movements like lifting and jumping. They also promote joint health by strengthening the knees and hips.",
                "Skipping is a high-intensity cardiovascular exercise that improves endurance, coordination, and agility. It engages multiple muscle groups, particularly the legs, core, and arms. Skipping helps to burn calories efficiently and enhances heart health. It can be done anywhere with minimal equipment—just a jump rope. Regular practice boosts overall fitness and promotes weight loss.",
                "Sit-ups are a core-strengthening exercise that primarily targets the abdominal muscles. To perform a sit-up, lie flat on your back with knees bent and feet flat on the floor. Engage your core, lifting your upper body toward your knees, then lower it back down in a controlled motion. This exercise helps improve posture, strengthens the core, and can enhance flexibility. It's often used as part of a full-body workout or as a fitness assessment exercise.",
                "Triceps dips are a bodyweight exercise that primarily targets the triceps, the muscles at the back of the upper arm. To perform triceps dips, you lower your body by bending your arms at the elbows while supporting yourself on parallel bars or a bench, then push back up. This movement also engages the chest and shoulders to a lesser extent. It's effective for building arm strength and toning the triceps."
        };

        view.findViewById(R.id.exersice1).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[0], exerciseDescriptions[0]));
        view.findViewById(R.id.exersice2).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[1], exerciseDescriptions[1]));
        view.findViewById(R.id.exersice3).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[2], exerciseDescriptions[2]));
        view.findViewById(R.id.exersice4).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[3], exerciseDescriptions[3]));
        view.findViewById(R.id.exersice5).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[4], exerciseDescriptions[4]));
        view.findViewById(R.id.exersice6).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[5], exerciseDescriptions[5]));
        view.findViewById(R.id.exersice7).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[6], exerciseDescriptions[6]));
        view.findViewById(R.id.exersice8).setOnClickListener(v -> openMainExerciseActivity(exerciseImages[7], exerciseDescriptions[7]));

        return view;
    }

    private void openMainExerciseActivity(int exerciseImage, String exerciseDescription) {
        Intent intent = new Intent(getActivity(), mainExercise_activity.class);
        intent.putExtra("exerciseImage", exerciseImage);
        intent.putExtra("exerciseDescription", exerciseDescription);
        startActivity(intent);
    }
}
