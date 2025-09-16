package com.example.resprude;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeActivityVegChinese extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipeveg);

        // Initialize RecyclerView
        RecyclerView recipeRecyclerView1 = findViewById(R.id.recipeRecyclerView1);
        recipeRecyclerView1.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of Recipe objects
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe("Mapo Tofu", "A spicy, savory dish made with tofu, fermented bean paste, and vegetables.\n" +"Ingredients:\n" +
                "\n" +
                "200g firm tofu (cubed)\n" +
                "2 tbsp soy sauce\n" +
                "1 tbsp fermented bean paste (doubanjiang)\n" +
                "1 tbsp hoisin sauce\n" +
                "1 tbsp ginger (minced)\n" +
                "1 garlic clove (minced)\n" +
                "1/2 cup vegetable broth\n" +
                "1 tbsp cornstarch (mixed with 2 tbsp water)\n" +
                "Green onions (for garnish)\n" +
                "Steps:\n" +
                "\n" +
                "Stir-fry ginger and garlic in oil until fragrant.\n" +
                "Add bean paste, soy sauce, hoisin sauce, and vegetable broth.\n" +
                "Add tofu and simmer for 5 minutes.\n" +
                "Stir in cornstarch mixture, cook until thickened.\n" +
                "Garnish with green onions and serve with rice.", R.drawable.mapo));

        recipes.add(new Recipe("Chinese Vegetable Spring Rolls", "Crispy rolls stuffed with seasoned veggies and served with dipping sauce\n"+"Ingredients:\n" +
                "\n" +
                "10 spring roll wrappers\n" +
                "1 cup cabbage (shredded)\n" +
                "1 carrot (julienned)\n" +
                "1/2 cup mushrooms (sliced)\n" +
                "2 tbsp soy sauce\n" +
                "1 tbsp cornstarch (mixed with water)\n" +
                "Oil for frying\n" +
                "Steps:\n" +
                "\n" +
                "Stir-fry cabbage, carrots, and mushrooms with soy sauce.\n" +
                "Let the mixture cool, then roll in wrappers.\n" +
                "Seal with cornstarch paste.\n" +
                "Fry until golden and crispy.\n" +
                "Serve with soy or sweet chili sauce.", R.drawable.spring));

        recipes.add(new Recipe("Vegetarian Chow Mein", "Stir-fried noodles with colorful vegetables and soy sauce.\n" +
                "Ingredients:\n" +
                "\n" +
                "200g chow mein noodles\n" +
                "1 cup broccoli florets\n" +
                "1 bell pepper (sliced)\n" +
                "1 carrot (julienned)\n" +
                "2 tbsp soy sauce\n" +
                "1 tbsp oyster sauce (vegetarian)\n" +
                "1 tsp sesame oil\n" +
                "1 garlic clove (minced)\n" +
                "Steps:\n" +
                "\n" +
                "Cook noodles according to package instructions.\n" +
                "Stir-fry garlic, carrots, bell pepper, and broccoli in oil.\n" +
                "Add noodles, soy sauce, oyster sauce, and sesame oil.\n" +
                "Stir well and cook for 2-3 minutes.\n" +
                "Serve hot.\n", R.drawable.chow));

        // Set the adapter for the RecyclerView
        RecipeAdapter adapter = new RecipeAdapter(recipes);
        recipeRecyclerView1.setAdapter(adapter);
    }
}
