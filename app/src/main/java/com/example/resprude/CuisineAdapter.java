package com.example.resprude;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CuisineAdapter extends RecyclerView.Adapter<CuisineAdapter.CuisineViewHolder> {

    private List<String> cuisineList;

    // Constructor to initialize the cuisine list
    public CuisineAdapter(List<String> cuisineList) {
        this.cuisineList = cuisineList;
    }

    @NonNull
    @Override
    public CuisineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the item layout for each cuisine item
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new CuisineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CuisineViewHolder holder, int position) {
        // Bind the data to each item
        String cuisine = cuisineList.get(position);
        holder.cuisineTextView.setText(cuisine);
    }

    @Override
    public int getItemCount() {
        return cuisineList.size();
    }

    static class CuisineViewHolder extends RecyclerView.ViewHolder {

        TextView cuisineTextView;

        public CuisineViewHolder(@NonNull View itemView) {
            super(itemView);
            cuisineTextView = itemView.findViewById(android.R.id.text1);
        }
    }
}
