package com.example.resprude;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeActivityIndian extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe);

        // Initialize RecyclerView
        RecyclerView recipeRecyclerView = findViewById(R.id.recipeRecyclerView);
        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of Recipe objects
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe("Butter Chicken", "Creamy and flavorful Indian dish \n Butter Chicken Recipe\n" +
                "Ingredients:\n" +
                "500g chicken (boneless, cut into pieces)\n" +
                "2 tbsp butter\n" +
                "1 onion (finely chopped)\n" +
                "2 tomatoes (pureed)\n" +
                "1/2 cup heavy cream\n" +
                "1 tbsp ginger-garlic paste\n" +
                "1 tbsp garam masala\n" +
                "1 tsp red chili powder\n" +
                "1 tsp turmeric powder\n" +
                "Salt to taste\n" +
                "Fresh coriander (for garnish)\n\n" +
                "Instructions:\n" +
                "Cook the Chicken:\n" +
                "\n" +
                "Heat butter in a pan. Add chicken pieces and cook until lightly browned. Set aside.\n" +
                "Make the Sauce:\n" +
                "\n" +
                "In the same pan, add chopped onions and sauté until golden.\n" +
                "Add ginger-garlic paste and sauté for another minute.\n" +
                "Add pureed tomatoes, red chili powder, turmeric, garam masala, and salt. Cook for 5-7 minutes until the sauce thickens.\n" +
                "Combine:\n" +
                "\n" +
                "Add the cooked chicken to the sauce and mix well.\n" +
                "Add cream, stir, and let it simmer for 5-10 minutes until the chicken is tender and the sauce is creamy.\n" +
                "Garnish:\n" +
                "\n" +
                "Garnish with fresh coriander leaves.\n" +
                "Serve:\n" +
                "\n" +
                "Serve hot with naan or rice!", R.drawable.butter_chicken));

        recipes.add(new Recipe("Mutton Biryani", "Rich and flavorful Indian dish \n Mutton Biryani Recipe\n"+"Ingredients:\n" +
                "\n" +
                "500g mutton (marinated with 1 cup yogurt, 1 tsp turmeric, 2 tsp chili powder, salt, and ginger-garlic paste for 1 hour)\n" +
                "2 cups basmati rice (soaked for 30 minutes)\n" +
                "2 onions, sliced\n" +
                "2 tomatoes, chopped\n" +
                "Whole spices (cloves, cardamom, cinnamon, bay leaf)\n" +
                "1/2 cup chopped mint & coriander\n" +
                "1 tsp garam masala\n" +
                "Oil/ghee\n" +
                "Steps:\n" +
                "\n" +
                "Cook Mutton: Sauté marinated mutton, pressure cook with 1/2 cup water for 4 whistles.\n" +
                "Prepare Rice: Boil rice with salt and whole spices until 70% done. Drain.\n" +
                "Make Masala: Fry onions, add tomatoes, cooked mutton, mint, coriander, and garam masala.\n" +
                "Layer: In a pot, layer rice over the mutton masala. Add saffron milk (optional).\n" +
                "Dum Cook: Cover and steam on low for 20 minutes.", R.drawable.muttonbiryani));


        recipes.add(new Recipe("Goan fish curry", "\n" +"A tangy and flavorful fish curry"+"Goan Fish Curry\n" +"Ingredients\n" +
                "500g fish (pomfret, kingfish, or any firm fish)\n" +
                "2 cups coconut milk (fresh or canned)\n" +
                "2 tbsp tamarind pulp\n" +
                "2 medium onions (finely chopped)\n" +
                "2 green chilies (slit)\n" +
                "2 tomatoes (pureed)\n" +
                "1 tsp turmeric powder\n" +
                "1 tsp red chili powder\n" +
                "2 tsp coriander powder\n" +
                "1 tbsp ginger-garlic paste\n" +
                "Salt, to taste\n" +
                "2 tbsp oil\n" +
                "Fresh coriander leaves (for garnish)\n" +
                "Steps\n" +
                "Prepare the Fish:\n" +
                "Clean and cut the fish into medium-sized pieces. Marinate with turmeric and salt for 10 minutes.\n" +
                "\n" +
                "Sauté the Base:\n" +
                "Heat oil in a pan. Add chopped onions and green chilies. Sauté until onions turn golden. Stir in the ginger-garlic paste and cook for 1 minute.\n" +
                "\n" +
                "Make the Masala:\n" +
                "Add pureed tomatoes, chili powder, and coriander powder. Cook until the oil separates.\n" +
                "\n" +
                "Add Coconut Milk:\n" +
                "Pour in the coconut milk and tamarind pulp. Stir well and bring to a gentle simmer. Adjust salt to taste.\n" +
                "\n" +
                "Cook the Fish:\n" +
                "Gently slide the fish pieces into the curry. Cook for 8-10 minutes on low heat until the fish is cooked through and tender.\n" +
                "\n" +
                "Garnish and Serve:\n" +
                "Sprinkle fresh coriander leaves on top and serve hot with steamed rice.", R.drawable.goan));
        recipes.add(new Recipe("Spicy Prawns Masala", "A rich and spicy prawn curry" +"Ingredients\n" +
                "500g prawns (cleaned and deveined)\n" +
                "2 onions (finely chopped)\n" +
                "2 tomatoes (pureed)\n" +
                "2 green chilies (slit)\n" +
                "1 tbsp ginger-garlic paste\n" +
                "1/2 tsp turmeric powder\n" +
                "1 tsp red chili powder\n" +
                "1 tsp garam masala\n" +
                "1 tsp coriander powder\n" +
                "Curry leaves (a handful)\n" +
                "2 tbsp oil\n" +
                "Salt, to taste\n" +
                "Fresh coriander leaves (for garnish)\n" +
                "Steps\n" +
                "Marinate the Prawns:\n" +
                "Mix prawns with turmeric and a pinch of salt. Set aside for 10 minutes.\n" +
                "\n" +
                "Sauté the Base:\n" +
                "Heat oil in a pan. Add curry leaves and chopped onions. Sauté until onions turn golden brown.\n" +
                "\n" +
                "Add Masala:\n" +
                "Stir in ginger-garlic paste and cook for a minute. Add tomato puree, chili powder, coriander powder, and garam masala. Cook until oil separates.\n" +
                "\n" +
                "Cook the Prawns:\n" +
                "Add marinated prawns to the masala. Cook on medium heat for 8-10 minutes until prawns turn pink and tender.\n" +
                "\n" +
                "Garnish and Serve:\n" +
                "Garnish with fresh coriander leaves and serve hot with steamed rice or roti.", R.drawable.prawn));

        // Set the adapter for the RecyclerView
        RecipeAdapter adapter = new RecipeAdapter(recipes);
        recipeRecyclerView.setAdapter(adapter);
    }
}
