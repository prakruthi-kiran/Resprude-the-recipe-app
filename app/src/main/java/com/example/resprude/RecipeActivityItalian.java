package com.example.resprude;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeActivityItalian extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe);

        // Initialize RecyclerView
        RecyclerView recipeRecyclerView = findViewById(R.id.recipeRecyclerView);
        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of Recipe objects
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe("Chicken Parmesan", "A crispy, breaded chicken cutlet topped with marinara sauce and melted cheese."+"Ingredients:\n" +
                "\n" +
                "2 chicken breasts (boneless and skinless)\n" +
                "1 cup breadcrumbs\n" +
                "1/2 cup grated Parmesan cheese\n" +
                "1 egg (beaten)\n" +
                "1 cup marinara sauce\n" +
                "1/2 cup shredded mozzarella cheese\n" +
                "Olive oil, salt, and pepper\n" +
                "Steps:\n" +
                "\n" +
                "Preheat oven to 180°C (350°F).\n" +
                "Season chicken with salt and pepper, then dip into the egg and coat with breadcrumb and Parmesan mixture.\n" +
                "Heat oil in a pan and cook chicken until golden brown on both sides.\n" +
                "Place chicken on a baking dish, top with marinara sauce and mozzarella cheese.\n" +
                "Bake for 15-20 minutes until the cheese is bubbly and golden. Serve with pasta or salad.", R.drawable.chickparm));

        recipes.add(new Recipe("Shrimp Scampi", "flavorful shrimp dish cooked in garlic, butter, and white wine.\n"+"Ingredients:\n" +
                "\n" +
                "500g shrimp (peeled and deveined)\n" +
                "4 cloves garlic (minced)\n" +
                "1/4 cup white wine\n" +
                "1/4 cup lemon juice\n" +
                "1/4 cup butter\n" +
                "2 tbsp olive oil\n" +
                "Fresh parsley (chopped)\n" +
                "Salt and pepper\n" +
                "Steps:\n" +
                "\n" +
                "Heat olive oil and butter in a pan. Add garlic and sauté for 1 minute.\n" +
                "Add shrimp, salt, and pepper, cook for 3-4 minutes until shrimp turn pink.\n" +
                "Pour in white wine and lemon juice, simmer for 2-3 minutes.\n" +
                "Garnish with fresh parsley and serve over pasta or with crusty bread.", R.drawable.scampi));


        recipes.add(new Recipe("Chicken Alfredo Pasta", "A creamy pasta with chicken in a rich, velvety Alfredo sauce.\n" +"Ingredients:\n" +
                "\n" +
                "2 chicken breasts (cubed)\n" +
                "250g fettuccine pasta\n" +
                "1 cup heavy cream\n" +
                "1/2 cup grated Parmesan cheese\n" +
                "2 tbsp butter\n" +
                "2 cloves garlic (minced)\n" +
                "Salt and pepper\n" +
                "Steps:\n" +
                "\n" +
                "Cook pasta according to package instructions.\n" +
                "In a pan, cook cubed chicken in butter, season with salt and pepper until golden and cooked through.\n" +
                "Add garlic, cook for 1 minute, then pour in heavy cream and bring to a simmer.\n" +
                "Stir in Parmesan cheese and cook until the sauce thickens.\n" +
                "Toss pasta in the sauce and chicken mixture, serve hot.\n", R.drawable.pasta_alfredo));

        recipes.add(new Recipe("Italian Meatballs", "Savory meatballs made with ground beef, seasoned with herbs and served in marinara sauce.\n" +"Ingredients:\n" +
                "\n" +
                "500g ground beef\n" +
                "1/2 cup breadcrumbs\n" +
                "1/4 cup grated Parmesan cheese\n" +
                "1 egg\n" +
                "2 cloves garlic (minced)\n" +
                "1 tsp dried oregano\n" +
                "1/2 cup marinara sauce\n" +
                "Olive oil for frying\n" +
                "Steps:\n" +
                "\n" +
                "Mix beef, breadcrumbs, egg, Parmesan, garlic, oregano, salt, and pepper. Form into meatballs.\n" +
                "Heat olive oil in a pan, fry meatballs until browned on all sides.\n" +
                "Add marinara sauce, cover, and simmer for 15 minutes.\n" +
                "Serve with spaghetti or on a hoagie bun for a meatball sub.", R.drawable.meatball));

        // Set the adapter for the RecyclerView
        RecipeAdapter adapter = new RecipeAdapter(recipes);
        recipeRecyclerView.setAdapter(adapter);
    }
}
