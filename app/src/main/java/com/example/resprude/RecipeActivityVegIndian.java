package com.example.resprude;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeActivityVegIndian extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipeveg);

        // Initialize RecyclerView
        RecyclerView recipeRecyclerView1 = findViewById(R.id.recipeRecyclerView1);
        recipeRecyclerView1.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of Recipe objects
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe("Channa masala", "Creamy and flavorful Indian dish \n Channa masala Recipe\n" +"Ingredients:\n" +
                "1 cup boiled chickpeas (chole)\n" +
                "1 onion (finely chopped)\n" +
                "2 tomatoes (pureed)\n" +
                "2 green chilies (slit)\n" +
                "1 tsp ginger-garlic paste\n" +
                "2 tbsp oil\n" +
                "1 tsp cumin seeds\n" +
                "1 tsp coriander powder\n" +
                "1/2 tsp turmeric powder\n" +
                "1 tsp red chili powder\n" +
                "1/2 tsp garam masala\n" +
                "Salt to taste\n" +
                "Fresh coriander leaves (for garnish)\n\n" +
                "Instructions:\n" +
                "Heat oil in a pan and add cumin seeds. Let them splutter.\n" +
                "Add chopped onion and sauté until golden brown.\n" +
                "Stir in ginger-garlic paste, cook for a minute.\n" +
                "Add tomato puree and cook until oil separates.\n" +
                "Mix in spices (coriander, turmeric, chili powder, and garam masala).\n" +
                "Add boiled chickpeas, salt, and a little water. Simmer for 5-7 minutes.\n" +
                "Garnish with coriander leaves and serve hot with roti or rice.", R.drawable.chole));
        recipes.add(new Recipe("Aloo Gobi", "A comforting curry made with potatoes and cauliflower in a flavorful spice mix.\n"+"Ingredients:\n" +
                "\n" +
                "2 potatoes (peeled and cubed)\n" +
                "1 medium cauliflower (cut into florets)\n" +
                "1 onion (chopped)\n" +
                "2 tomatoes (chopped)\n" +
                "1 tsp cumin seeds\n" +
                "1 tsp turmeric powder\n" +
                "1 tsp coriander powder\n" +
                "1 tsp garam masala\n" +
                "2 green chilies (slit)\n" +
                "Fresh coriander leaves (for garnish)\n" +
                "Oil, salt to taste\n" +
                "Steps:\n" +
                "\n" +
                "Heat oil in a pan, add cumin seeds and sauté for 30 seconds.\n" +
                "Add onions, green chilies, and cook until onions turn golden.\n" +
                "Stir in tomatoes and cook until soft. Add turmeric, coriander powder, and salt.\n" +
                "Add potatoes and cauliflower, mix well. Cover and cook for 10-15 minutes.\n" +
                "Sprinkle garam masala, garnish with coriander leaves, and serve with roti or rice.", R.drawable.aloogobi));

        recipes.add(new Recipe("Palak Paneer", "A nutritious curry made with spinach and paneer in a spiced gravy\n" +
                "\n" +
                "Ingredients:\n" +
                "2 cups spinach (blanched and pureed)\n" +
                "200g paneer (cubed)\n" +
                "1 onion (chopped)\n" +
                "2 tomatoes (chopped)\n" +
                "1 tsp ginger-garlic paste\n" +
                "1 tsp cumin seeds\n" +
                "1 tsp garam masala\n" +
                "1 tsp red chili powder\n" +
                "Fresh cream (optional)\n" +
                "Oil, salt to taste\n" +
                "Steps:\n" +
                "\n" +
                "Heat oil, add cumin seeds, and sauté onions until golden.\n" +
                "Add ginger-garlic paste and cook for 1 minute, then add tomatoes.\n" +
                "Add red chili powder, garam masala, and cook until oil separates.\n" +
                "Stir in spinach puree and cook for 5 minutes. Add salt.\n" +
                "Add paneer cubes and cook for 2-3 minutes. Optionally, add cream for richness. Serve with roti or rice.", R.drawable.palak));
        recipes.add(new Recipe("Dhokla", "A savory steamed cake made from fermented rice and chickpea flour, popular in Gujarat\n"+"Ingredients:\n" +
                "\n" +
                "1 cup chickpea flour (besan)\n" +
                "1/2 cup rice flour\n" +
                "1/2 cup yogurt\n" +
                "1 tsp ginger-green chili paste\n" +
                "1 tsp mustard seeds\n" +
                "1 tsp cumin seeds\n" +
                "1/2 tsp turmeric powder\n" +
                "1 tbsp sugar\n" +
                "1 tbsp lemon juice\n" +
                "1/2 tsp baking soda\n" +
                "Salt to taste\n" +
                "Oil for greasing\n" +
                "Steps:\n" +
                "\n" +
                "Mix chickpea flour, rice flour, yogurt, ginger-chili paste, turmeric, sugar, and salt to form a smooth batter. Let it ferment for 4-6 hours.\n" +
                "Add baking soda and lemon juice to the batter before steaming.\n" +
                "Grease a steamer tray, pour in the batter, and steam for 15-20 minutes.\n" +
                "In a separate pan, heat oil, add mustard seeds and cumin seeds, and pour the tempering over the steamed dhokla.\n" +
                "Garnish with fresh coriander and serve with green chutney.", R.drawable.dhokla));

        // Set the adapter for the RecyclerView
        RecipeAdapter adapter = new RecipeAdapter(recipes);
        recipeRecyclerView1.setAdapter(adapter);
    }
}
