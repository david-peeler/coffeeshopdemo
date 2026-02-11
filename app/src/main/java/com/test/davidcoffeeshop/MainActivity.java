package com.test.davidcoffeeshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "EXTRA_NAME";
    public static final String EXTRA_COFFEE = "EXTRA_COFFEE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText nameEditText = findViewById(R.id.etName);
        RadioGroup coffeeGroup = findViewById(R.id.rgCoffeeType);
        Button orderButton = findViewById(R.id.btnOrder);

        orderButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a name for the order", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = coffeeGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a coffee type", Toast.LENGTH_SHORT).show();
                return;
            }

            String coffeeType;
            if (selectedId == R.id.rbLatte) {
                coffeeType = "Latte";
            } else if (selectedId == R.id.rbCappuccino) {
                coffeeType = "Cappuccino";
            } else if (selectedId == R.id.rbBlackCoffee) {
                coffeeType = "Black Coffee";
            } else {
                coffeeType = "Coffee";
            }

            Intent intent = new Intent(MainActivity.this, ConfirmationActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_COFFEE, coffeeType);
            startActivity(intent);
        });
    }
}
