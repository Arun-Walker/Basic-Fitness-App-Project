package com.example.fitness_app;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class bmiCalculator_activity extends AppCompatActivity {

    private EditText editTextAge, editTextWeight, editTextHeight;
    private Spinner spinnerGender;
    private TextView textViewBMIResult, textViewBMICategory;
    private Button buttonCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bmi_calculator_activity);

        // Initialize views
        editTextAge = findViewById(R.id.editTextAge);
        editTextWeight = findViewById(R.id.editTextWeight);
        editTextHeight = findViewById(R.id.editTextHeight);
        spinnerGender = findViewById(R.id.spinnerGender);
        textViewBMIResult = findViewById(R.id.textViewBMIResult);
        textViewBMICategory = findViewById(R.id.textViewBMICategory);
        buttonCalculate = findViewById(R.id.buttonCalculate);

        // Populate the spinner with gender options
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.gender_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGender.setAdapter(adapter);

        // Set a listener for the Calculate button
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {
        // Get the input values
        String ageString = editTextAge.getText().toString();
        String weightString = editTextWeight.getText().toString();
        String heightString = editTextHeight.getText().toString();
        String gender = spinnerGender.getSelectedItem().toString();

        if (ageString.isEmpty() || weightString.isEmpty() || heightString.isEmpty()) {
            Toast.makeText(getApplicationContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageString);
        float weight = Float.parseFloat(weightString);
        float height = Float.parseFloat(heightString);

        height = height / 100; // Convert height from cm to meters
        float bmi = weight / (height * height);

        textViewBMIResult.setText(String.format("BMI: %.2f\nGender: %s", bmi, gender));

        String bmiCategory = getBMICategory(bmi);
        textViewBMICategory.setText("Category: " + bmiCategory);
    }

    private String getBMICategory(float bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            return "Normal";
        } else if (bmi >= 25 && bmi < 29.9) {
            return "Overweight";
        } else {
            return "Obesity";
        }
    }
}
