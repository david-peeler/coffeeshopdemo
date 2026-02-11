package com.test.davidcoffeeshop;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String coffee = getIntent().getStringExtra(MainActivity.EXTRA_COFFEE);

        if (name == null) name = "";
        if (coffee == null) coffee = "";

        TextView title = findViewById(R.id.tvConfirmationTitle);
        TextView details = findViewById(R.id.tvConfirmationDetails);
        Button done = findViewById(R.id.btnDone);

        title.setText("Order Confirmed!");
        details.setText("Name: " + name + "\nCoffee: " + coffee);

        done.setOnClickListener(v -> finish());
    }
}
