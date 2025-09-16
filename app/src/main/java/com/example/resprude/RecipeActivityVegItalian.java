package com.example.resprude;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeActivityVegItalian extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipeveg);

        // Initialize RecyclerView
        RecyclerView recipeRecyclerView1 = findViewById(R.id.recipeRecyclerView1);
        recipeRecyclerView1.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of Recipe objects
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe("Eggplant Parmesan ", "Layers of fried eggplant, marinara sauce, and melted cheese" +"Ingredients:\n" +
                "\n" +
                "2 medium eggplants (sliced into 1/4-inch rounds)\n" +
                "2 cups marinara sauce\n" +
                "1 1/2 cups mozzarella cheese (shredded)\n" +
                "1/2 cup Parmesan cheese (grated)\n" +
                "1 cup breadcrumbs\n" +
                "2 eggs (beaten)\n" +
                "Olive oil for frying\n" +
                "Fresh basil leaves (for garnish)\n" +
                "Salt and pepper to taste\n" +
                "Steps:\n" +
                "\n" +
                "Coat eggplant slices in beaten eggs, then breadcrumbs. Fry in hot olive oil until golden and crispy.\n" +
                "Preheat oven to 375°F (190°C).\n" +
                "In a baking dish, layer fried eggplant, marinara sauce, mozzarella, and Parmesan. Repeat layers.\n" +
                "Bake for 25-30 minutes until bubbly and golden on top. Garnish with fresh basil before serving.", R.drawable.eggplant));

        recipes.add(new Recipe("Mushroom Risotto", "A creamy, comforting rice dish made with mushrooms and Parmesan.\n"+"Ingredients:\n" +
                "\n" +
                "1 cup Arborio rice\n" +
                "1 cup mushrooms (sliced)\n" +
                "1 small onion (chopped)\n" +
                "2 tbsp olive oil\n" +
                "1/2 cup white wine\n" +
                "4 cups vegetable broth (kept warm)\n" +
                "1/2 cup Parmesan cheese (grated)\n" +
                "1 tbsp butter\n" +
                "Fresh parsley (for garnish)\n" +
                "Salt and pepper to taste\n" +
                "Steps:\n" +
                "\n" +
                "Heat olive oil in a pan, add onions, and sauté until soft.\n" +
                "Add mushrooms and cook until browned. Stir in Arborio rice and cook for 2 minutes.\n" +
                "Pour in the white wine and cook until evaporated.\n" +
                "Add vegetable broth, one ladle at a time, stirring constantly until the rice is creamy and cooked through (about 20-25 minutes).\n" +
                "Stir in butter and Parmesan cheese. Season with salt and pepper. Garnish with parsley and serve.", R.drawable.mushris));

        recipes.add(new Recipe("Lasagna", "A layered dish with pasta, rich tomato sauce, creamy béchamel, and cheese, perfect for a hearty meal.\n" +
                "\n" +     "Tomato Sauce: 2 tbsp olive oil, 1 onion (chopped), 2 garlic cloves (minced), 1 can crushed tomatoes, 2 tbsp tomato paste, oregano, basil, salt, pepper.\n" +
                "Béchamel Sauce: 4 tbsp butter, 1/4 cup flour, 3 cups milk, nutmeg, salt, pepper.\n" +
                "Others: 9-12 lasagna noodles, 2 cups ricotta cheese, 1 1/2 cups shredded mozzarella, 1/2 cup Parmesan, spinach, zucchini.\n" +
                "Steps:\n" +
                "\n" +
                "Tomato Sauce: Sauté onion and garlic, add tomatoes, paste, and seasonings. Simmer for 20 minutes.\n" +
                "Béchamel Sauce: Cook butter and flour, whisk in milk, then season and thicken.\n" +
                "Prepare Veggies: Sauté spinach and zucchini.\n" +
                "Boil Noodles: Cook noodles (or use no-boil).\n" +
                "Assemble: In a baking dish, layer sauce, noodles, ricotta, veggies, béchamel, mozzarella, and Parmesan.\n" +
                "Bake: Cover with foil, bake at 375°F (190°C) for 30 minutes, remove foil, bake 10 more minutes.\n" +
                "Serve: Let rest for 10 minutes, slice, and enjoy!", R.drawable.lasagna));

        // Set the adapter for the RecyclerView
        RecipeAdapter adapter = new RecipeAdapter(recipes);
        recipeRecyclerView1.setAdapter(adapter);
    }
}
