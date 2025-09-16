package com.example.resprude;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Method for handling the "Veg" button click
    public void onVegButtonClick(View view) {
        Intent intent = new Intent(MainActivity.this, CuisineActivityveg.class);
        intent.putExtra("category", "veg");
        startActivity(intent);
    }

    // Method for handling the "Non-Veg" button click
    public void onNonVegButtonClick(View view) {
        Intent intent = new Intent(MainActivity.this, CuisineActivity.class);
        intent.putExtra("category", "nonveg"); // Pass category to CuisineActivity
        startActivity(intent); // Start the CuisineActivity
    }
}
