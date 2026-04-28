package com.example.appmerca1a;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_categories) {
                // startActivity(new Intent(this, CategoriesActivity.class));
                return true;
            } else if (id == R.id.nav_orders) {
                // startActivity(new Intent(this, OrdersActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                // startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }

            return false;
        });
    }
}