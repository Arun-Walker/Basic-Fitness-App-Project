package com.example.fitness_app;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class diets_frame extends Fragment {

    public diets_frame() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_diets_frame, container, false);

        // Array of exercise images
        int[] dietImages = {
                R.drawable.diet1,
                R.drawable.diet2,
                R.drawable.diet3,
                R.drawable.diet4,
                R.drawable.diet5,
                R.drawable.diet6,
                R.drawable.diet7,
                R.drawable.diet8
        };

        String[] dietDescriptions = {
                "Grain cereals are a popular source of essential nutrients, including carbohydrates, fiber, vitamins, and minerals. Common examples include oats, wheat, rice, and corn. They are often consumed as breakfast foods, such as in porridge or cereals. Grain cereals provide long-lasting energy and promote digestive health due to their high fiber content. They are versatile, easily customizable with fruits, nuts, or dairy, making them a nutritious addition to any diet.",
                "The banana is a tropical fruit known for its sweet taste and creamy texture. It is rich in potassium, which helps maintain heart health and muscle function. Bananas also provide essential vitamins like vitamin C and B6, supporting immune function and energy metabolism. They are a convenient, portable snack and are often used in smoothies, desserts, or eaten raw. Bananas are a great source of fiber, promoting digestive health.",
                "Berries are small, nutrient-dense fruits that come in a variety of types, including strawberries, blueberries, raspberries, and blackberries. They are rich in antioxidants, vitamins, and fiber, promoting heart health and improving digestion. Regular consumption of berries can support immunity, enhance brain function, and reduce the risk of chronic diseases. Many berries are low in calories, making them a healthy snack option.",
                "\"Veggies & Hummus\" is a healthy snack pairing that combines fresh vegetables with creamy hummus. It's a great source of fiber, vitamins, and minerals from the vegetables, while hummus provides a rich dose of protein and healthy fats. This combo is perfect for those seeking a nutritious, filling snack or appetizer. It's quick to prepare, versatile, and can be customized with different veggie and hummus flavors. Ideal for a balanced diet.",
                "Peanut butter is a spread made from ground peanuts, typically blended with oil, salt, and sometimes sugar. It is rich in healthy fats, protein, and essential vitamins, making it a nutritious snack or ingredient in various dishes. Peanut butter is versatile and can be used in sandwiches, smoothies, or baked goods. It offers a creamy or chunky texture depending on the variety. Its popularity has surged due to its delicious taste and health benefits when consumed in moderation.",
                "Lettuce is a leafy green vegetable commonly used in salads and sandwiches. It belongs to the Asteraceae family and is known for its crisp texture and mild flavor. Lettuce is low in calories and rich in vitamins A and K, making it a healthy addition to various dishes. It also contains antioxidants and water, helping with hydration. There are different varieties of lettuce, including Romaine, Iceberg, and Butterhead.",
                "\"Fish fry\" is a popular dish made by coating fish fillets in a seasoned batter or breadcrumbs and frying them until crispy and golden. The fish used can vary, often including varieties like tilapia, cod, or catfish. This dish is commonly served with sides such as fries, coleslaw, or rice. Fish fry is especially favored in Southern and coastal cuisines. It’s a flavorful, crispy, and satisfying meal that combines savory seasoning with tender fish.",
                "Health drinks are beverages formulated to provide essential nutrients, vitamins, and minerals that support overall well-being. They are often consumed to boost energy, improve immunity, and aid in hydration. Many health drinks are designed to supplement a balanced diet and enhance physical performance. They can include ingredients like protein, fiber, antioxidants, and probiotics. Common examples include smoothies, protein shakes, and fortified juices."
        };

        view.findViewById(R.id.diet1).setOnClickListener(v -> openMainDietActivity(dietImages[0], dietDescriptions[0]));
        view.findViewById(R.id.diet2).setOnClickListener(v -> openMainDietActivity(dietImages[1], dietDescriptions[1]));
        view.findViewById(R.id.diet3).setOnClickListener(v -> openMainDietActivity(dietImages[2], dietDescriptions[2]));
        view.findViewById(R.id.diet4).setOnClickListener(v -> openMainDietActivity(dietImages[3], dietDescriptions[3]));
        view.findViewById(R.id.diet5).setOnClickListener(v -> openMainDietActivity(dietImages[4], dietDescriptions[4]));
        view.findViewById(R.id.diet6).setOnClickListener(v -> openMainDietActivity(dietImages[5], dietDescriptions[5]));
        view.findViewById(R.id.diet7).setOnClickListener(v -> openMainDietActivity(dietImages[6], dietDescriptions[6]));
        view.findViewById(R.id.diet8).setOnClickListener(v -> openMainDietActivity(dietImages[7], dietDescriptions[7]));

        return view;
    }

    private void openMainDietActivity(int dietImage, String dietDescription) {
        Intent intent = new Intent(getActivity(), mainDiets_activity.class);
        intent.putExtra("dietImage", dietImage);
        intent.putExtra("dietDescription", dietDescription);
        startActivity(intent);
    }
}
