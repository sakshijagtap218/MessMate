package com.sparkstudio.messmate;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class dashboard extends AppCompatActivity {

    Button btnBook, btnBill, btnAddMenu,btnLogout;
    TextView tvMenu;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvMenu = findViewById(R.id.tvMenu);
        btnBook = findViewById(R.id.btnBook);
        btnBill = findViewById(R.id.btnBill);
        btnAddMenu = findViewById(R.id.btnAddMenu);
        btnLogout = findViewById(R.id.btnLogout);

        preferences = getSharedPreferences("MenuData", MODE_PRIVATE);

        // Load saved menu on start
        String savedMenu = preferences.getString("today_menu", "No Menu Added");
        tvMenu.setText(savedMenu);

        btnBook.setOnClickListener(v -> {
            Toast.makeText(this, "Meal Booked!", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = getSharedPreferences("UserPrefs", MODE_PRIVATE).edit();
            editor.putBoolean("isLoggedIn", false);  // clear login session
            editor.apply();

            startActivity(new Intent(dashboard.this, LoginActivity.class));
            finish();
        });



        btnAddMenu.setOnClickListener(v -> showMenuDialog());
    }

    private void showMenuDialog() {
        // Create input box
        EditText input = new EditText(this);
        input.setHint("Enter today's menu");

        // Pre-fill old menu
        input.setText(preferences.getString("today_menu", ""));

        // Dialog box
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add / Update Menu");
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newMenu = input.getText().toString().trim();
            if (!newMenu.isEmpty()) {
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("today_menu", newMenu);
                editor.apply();

                tvMenu.setText(newMenu);
                Toast.makeText(this, "Menu saved!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Menu cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
