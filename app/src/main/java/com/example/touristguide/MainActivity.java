package com.example.touristguide;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TouristSpotAdapter adapter;
    private List<TouristSpot> touristSpotList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.tourist_spot_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize Data List
        touristSpotList = new ArrayList<>();
        populateData();

        // Initialize Adapter and attach to RecyclerView
        adapter = new TouristSpotAdapter(touristSpotList, this);
        recyclerView.setAdapter(adapter);
    }

    private void populateData() {
        touristSpotList.add(new TouristSpot("Taj Mahal", "Historical Monument", "A beautiful ivory-white marble mausoleum on the right bank of the river Yamuna.", "4.9/5"));
        touristSpotList.add(new TouristSpot("Colosseum", "Historical Monument", "An oval amphitheatre in the centre of the city of Rome, Italy.", "4.8/5"));
        touristSpotList.add(new TouristSpot("Eiffel Tower", "Monument", "A wrought-iron lattice tower on the Champ de Mars in Paris, France.", "4.7/5"));
        touristSpotList.add(new TouristSpot("Louvre Museum", "Museum", "The world's largest art museum and a historic monument in Paris.", "4.8/5"));
        touristSpotList.add(new TouristSpot("Central Park", "Park", "An urban park in New York City located between the Upper West and Upper East Sides of Manhattan.", "4.8/5"));
        touristSpotList.add(new TouristSpot("Machu Picchu", "Historical Site", "A 15th-century Inca citadel located in the Eastern Cordillera of southern Peru.", "4.9/5"));
        touristSpotList.add(new TouristSpot("Great Wall of China", "Historical Monument", "A series of fortifications that were built across the historical northern borders of ancient Chinese states.", "4.7/5"));
        touristSpotList.add(new TouristSpot("Sydney Opera House", "Performing Arts Center", "A multi-venue performing arts centre in Sydney, Australia.", "4.8/5"));
    }
}