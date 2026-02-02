package com.example.listycity;

import android.os.Bundle;

import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cityListView;
    EditText cityInput;
    Button addCityBtn, deleteCityBtn;

    ArrayList<String> cityList;
    ArrayAdapter<String> cityAdapter;

    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityListView = findViewById(R.id.cityListView);
        cityInput = findViewById(R.id.cityInput);
        addCityBtn = findViewById(R.id.addCityBtn);
        deleteCityBtn = findViewById(R.id.deleteCityBtn);

        // Initial cities
        cityList = new ArrayList<>();
        cityList.add("Edmonton");
        cityList.add("Toronto");
        cityList.add("Vancouver");

        cityAdapter = new ArrayAdapter<>(
                this,
                R.layout.content,
                cityList
        );

        cityListView.setAdapter(cityAdapter);


        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            Toast.makeText(this,
                    "Selected: " + cityList.get(position),
                    Toast.LENGTH_SHORT).show();
        });


        addCityBtn.setOnClickListener(v -> {
            String cityName = cityInput.getText().toString().trim();
            if (!cityName.isEmpty()) {
                cityList.add(cityName);
                cityAdapter.notifyDataSetChanged();
                cityInput.setText("");
            }
        });



        deleteCityBtn.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                cityList.remove(selectedPosition);
                cityAdapter.notifyDataSetChanged();
                selectedPosition = -1;
            }
        });
    }
}
