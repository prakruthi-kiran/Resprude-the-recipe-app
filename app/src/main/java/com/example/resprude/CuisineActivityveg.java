package com.example.resprude;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CuisineActivityveg extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuisineveg);

        TextView tvCuisineType = findViewById(R.id.tvCuisineTypeveg);
        Button btnIndian = findViewById(R.id.btnIndianveg);
        Button btnItalian = findViewById(R.id.btnItalianveg);
        Button btnChinese = findViewById(R.id.btnChineseveg);

        String type = getIntent().getStringExtra("type");
        tvCuisineType.setText("Selected: " + type);

        btnIndian.setOnClickListener(v -> openRecipeActivity(type, "Indian", RecipeActivityVegIndian.class));
        btnItalian.setOnClickListener(v -> openRecipeActivity(type, "Italian", RecipeActivityVegItalian.class));
        btnChinese.setOnClickListener(v -> openRecipeActivity(type, "Chinese", RecipeActivityVegChinese.class));
    }

    private void openRecipeActivity(String type, String cuisine, Class<?> activityClass) {
        Intent intent = new Intent(CuisineActivityveg.this, activityClass);
        intent.putExtra("type", type);
        intent.putExtra("cuisine", cuisine);
        startActivity(intent);
    }
}
