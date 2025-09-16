package com.example.resprude;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CuisineActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuisine);

        TextView tvCuisineType = findViewById(R.id.tvCuisineType);
        Button btnIndian = findViewById(R.id.btnIndian);
        Button btnItalian = findViewById(R.id.btnItalian);
        Button btnChinese = findViewById(R.id.btnChinese);

        String type = getIntent().getStringExtra("type");
        tvCuisineType.setText("Selected: " + type);

        btnIndian.setOnClickListener(v -> openRecipeActivity(type, "Indian", RecipeActivityIndian.class));
        btnItalian.setOnClickListener(v -> openRecipeActivity(type, "Italian", RecipeActivityItalian.class));
        btnChinese.setOnClickListener(v -> openRecipeActivity(type, "Chinese", RecipeActivityChinese.class));
    }

    private void openRecipeActivity(String type, String cuisine, Class<?> activityClass) {
        Intent intent = new Intent(CuisineActivity.this, activityClass);
        intent.putExtra("type", type);
        intent.putExtra("cuisine", cuisine);
        startActivity(intent);
    }
}
