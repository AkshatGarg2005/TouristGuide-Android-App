package com.example.touristguide;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TouristSpotAdapter extends RecyclerView.Adapter<TouristSpotAdapter.ViewHolder> {

    private List<TouristSpot> touristSpotList;
    private Context context;

    public TouristSpotAdapter(List<TouristSpot> touristSpotList, Context context) {
        this.touristSpotList = touristSpotList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tourist_spot, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TouristSpot spot = touristSpotList.get(position);

        holder.textName.setText(spot.getName());
        holder.textCategory.setText(spot.getCategory());
        holder.textDescription.setText(spot.getShortDescription());
        holder.textRating.setText(spot.getRating());

        // Crucial Logic: Add an OnClickListener to the "Locate on Map" button. 
        // Inside the click listener, create an Implicit Intent to open Google Maps searching for the spot's name.
        holder.buttonLocate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Creates an implicit intent to view a location on Google Maps
                Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(spot.getName()));
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");

                // Start the map activity
                context.startActivity(mapIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return touristSpotList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textName;
        TextView textCategory;
        TextView textDescription;
        TextView textRating;
        Button buttonLocate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.text_spot_name);
            textCategory = itemView.findViewById(R.id.text_spot_category);
            textDescription = itemView.findViewById(R.id.text_spot_description);
            textRating = itemView.findViewById(R.id.text_spot_rating);
            buttonLocate = itemView.findViewById(R.id.button_locate);
        }
    }
}