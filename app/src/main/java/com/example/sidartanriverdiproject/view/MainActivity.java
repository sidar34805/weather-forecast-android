package com.example.sidartanriverdiproject.view;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sidartanriverdiproject.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText cityInput = findViewById(R.id.cityInput);
        Button searchButton = findViewById(R.id.searchButton);

        searchButton.setOnClickListener(v -> {
            String cityName = cityInput.getText().toString().trim();

            if (cityName.isEmpty()) {
                Toast.makeText(MainActivity.this, R.string.toast_enter_city, Toast.LENGTH_SHORT).show();
            } else {
                // Pass the entered city name and navigate to the ForecastActivity
                Intent intent = new Intent(MainActivity.this, ForecastActivity.class);
                intent.putExtra("CITY_NAME", cityName);
                startActivity(intent);
            }
        });
    }
}