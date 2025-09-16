package com.example.resprude;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeActivityChinese extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe);

        // Initialize RecyclerView
        RecyclerView recipeRecyclerView = findViewById(R.id.recipeRecyclerView);
        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of Recipe objects
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe("Kung Pao Chicken", "A spicy, savory stir-fry with chicken, peanuts, and chili peppers.\n"+"Ingredients:\n" +
                "\n" +
                "500g boneless chicken (cut into cubes)\n" +
                "2 tbsp soy sauce\n" +
                "1 tbsp rice vinegar\n" +
                "1 tbsp hoisin sauce\n" +
                "1 tbsp sugar\n" +
                "1/4 cup peanuts\n" +
                "5-6 dried red chilies\n" +
                "1/2 onion (sliced)\n" +
                "1 bell pepper (sliced)\n" +
                "2 tbsp oil\n" +
                "1 tsp ginger (minced)\n" +
                "1 tsp garlic (minced)\n" +
                "Salt to taste\n" +
                "Steps:\n" +
                "\n" +
                "Mix chicken with soy sauce, vinegar, and sugar, set aside for 15 minutes.\n" +
                "Heat oil in a pan, add dried chilies and sauté for 1 minute.\n" +
                "Add ginger, garlic, onion, and bell pepper, stir-fry for 2-3 minutes.\n" +
                "Add marinated chicken and cook until browned.\n" +
                "Stir in peanuts and hoisin sauce, cook for another 2 minutes. Serve with steamed rice.", R.drawable.kungpao));

        recipes.add(new Recipe("Sweet and Sour Pork", "A flavorful dish with crispy pork in a tangy sweet and sour sauce..\n"+"Ingredients:\n" +
                "\n" +
                "500g pork (cubed)\n" +
                "1/4 cup cornstarch\n" +
                "1 egg (beaten)\n" +
                "1/2 onion (sliced)\n" +
                "1 bell pepper (sliced)\n" +
                "1/2 cup pineapple chunks\n" +
                "1/4 cup vinegar\n" +
                "1/4 cup sugar\n" +
                "2 tbsp ketchup\n" +
                "1 tbsp soy sauce\n" +
                "2 tbsp oil\n" +
                "Steps:\n" +
                "\n" +
                "Coat pork cubes with cornstarch and dip in beaten egg.\n" +
                "Fry the pork in hot oil until golden and crispy. Set aside.\n" +
                "In a separate pan, sauté onions and bell pepper for 2-3 minutes.\n" +
                "Add vinegar, sugar, ketchup, and soy sauce to make the sauce, and simmer.\n" +
                "Add fried pork and pineapple chunks, toss well to coat. Serve with rice.", R.drawable.pork));


        recipes.add(new Recipe("Black Bean Sauce Fish", "A flavorful fish dish cooked in a savory black bean sauce.\n" +"Ingredients:\n" +
                "\n" +
                "500g fish fillets (cod or any firm white fish)\n" +
                "2 tbsp fermented black beans\n" +
                "1 tbsp soy sauce\n" +
                "1 tbsp rice wine\n" +
                "1 tsp sugar\n" +
                "2 cloves garlic (minced)\n" +
                "1/2 onion (sliced)\n" +
                "1 bell pepper (sliced)\n" +
                "2 tbsp oil\n" +
                "Fresh cilantro (for garnish)\n" +
                "Steps:\n" +
                "\n" +
                "Heat oil in a pan, add garlic, onion, and bell pepper, sauté for 2-3 minutes.\n" +
                "Stir in fermented black beans, soy sauce, rice wine, and sugar.\n" +
                "Add fish fillets, cook gently for 5-7 minutes until the fish is cooked through.\n" +
                "Garnish with cilantro and serve with steamed rice.", R.drawable.blackbean));

        recipes.add(new Recipe("Honey Chicken", "A crispy and sweet chicken dish coated in a honey glaze.\n" +"Ingredients:\n" +
                "\n" +
                "500g chicken (cut into bite-sized pieces)\n" +
                "1/2 cup flour\n" +
                "1 egg (beaten)\n" +
                "2 tbsp soy sauce\n" +
                "2 tbsp honey\n" +
                "1 tbsp rice vinegar\n" +
                "2 tbsp oil\n" +
                "Salt to taste\n" +
                "Steps:\n" +
                "\n" +
                "Coat chicken pieces in flour and dip into the beaten egg.\n" +
                "Fry the chicken until crispy and golden. Set aside.\n" +
                "In a separate pan, mix soy sauce, honey, and rice vinegar. Bring to a simmer.\n" +
                "Add fried chicken and toss to coat with the sauce.\n" +
                "Serve with steamed rice or noodles.", R.drawable.honeychick));

        // Set the adapter for the RecyclerView
        RecipeAdapter adapter = new RecipeAdapter(recipes);
        recipeRecyclerView.setAdapter(adapter);
    }
}
