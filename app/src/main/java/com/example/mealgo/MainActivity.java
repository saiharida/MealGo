package com.example.mealgo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView mealName1 =
                findViewById(R.id.mealCard1)
                        .findViewById(R.id.tvMealName);

        TextView mealPrice1 =
                findViewById(R.id.mealCard1)
                        .findViewById(R.id.tvMealPrice);

        ImageView mealImage1 =
                findViewById(R.id.mealCard1)
                        .findViewById(R.id.ivMeal);

        mealName1.setText("Chicken Biriyani");
        mealPrice1.setText("₹180");
        mealImage1.setImageResource(
                R.drawable.chicken_biriyani
        );

        TextView mealName2 =
                findViewById(R.id.mealCard2)
                        .findViewById(R.id.tvMealName);

        TextView mealPrice2 =
                findViewById(R.id.mealCard2)
                        .findViewById(R.id.tvMealPrice);

        ImageView mealImage2 =
                findViewById(R.id.mealCard2)
                        .findViewById(R.id.ivMeal);

        mealName2.setText("Chicken Fried Rice");
        mealPrice2.setText("₹150");
        mealImage2.setImageResource(
                R.drawable.chicken_fried_rice
        );

        TextView mealName3 =
                findViewById(R.id.mealCard3)
                        .findViewById(R.id.tvMealName);

        TextView mealPrice3 =
                findViewById(R.id.mealCard3)
                        .findViewById(R.id.tvMealPrice);

        ImageView mealImage3 =
                findViewById(R.id.mealCard3)
                        .findViewById(R.id.ivMeal);

        mealName3.setText("Veg Meals");
        mealPrice3.setText("₹120");
        mealImage3.setImageResource(
                R.drawable.veg_meals
        );

        // Chicken Biriyani
        Button addButton1 =
                findViewById(R.id.mealCard1)
                        .findViewById(R.id.btnAddToCart);

        addButton1.setOnClickListener(v -> {

            SharedPreferences preferences =
                    getSharedPreferences(
                            "MealGoCart",
                            MODE_PRIVATE
                    );

            int quantity =
                    preferences.getInt(
                            "chicken_biriyani_quantity",
                            0
                    );

            quantity++;

            preferences.edit()
                    .putBoolean(
                            "chicken_biriyani",
                            true
                    )
                    .putInt(
                            "chicken_biriyani_quantity",
                            quantity
                    )
                    .apply();

            Toast.makeText(
                    MainActivity.this,
                    "Chicken Biriyani added to cart",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Chicken Fried Rice
        Button addButton2 =
                findViewById(R.id.mealCard2)
                        .findViewById(R.id.btnAddToCart);

        addButton2.setOnClickListener(v -> {

            SharedPreferences preferences =
                    getSharedPreferences(
                            "MealGoCart",
                            MODE_PRIVATE
                    );

            int quantity =
                    preferences.getInt(
                            "chicken_fried_rice_quantity",
                            0
                    );

            quantity++;

            preferences.edit()
                    .putBoolean(
                            "chicken_fried_rice",
                            true
                    )
                    .putInt(
                            "chicken_fried_rice_quantity",
                            quantity
                    )
                    .apply();

            Toast.makeText(
                    MainActivity.this,
                    "Chicken Fried Rice added to cart",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Veg Meals
        Button addButton3 =
                findViewById(R.id.mealCard3)
                        .findViewById(R.id.btnAddToCart);

        addButton3.setOnClickListener(v -> {

            SharedPreferences preferences =
                    getSharedPreferences(
                            "MealGoCart",
                            MODE_PRIVATE
                    );

            int quantity =
                    preferences.getInt(
                            "veg_meals_quantity",
                            0
                    );

            quantity++;

            preferences.edit()
                    .putBoolean(
                            "veg_meals",
                            true
                    )
                    .putInt(
                            "veg_meals_quantity",
                            quantity
                    )
                    .apply();

            Toast.makeText(
                    MainActivity.this,
                    "Veg Meals added to cart",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // View Cart
        Button viewCartButton =
                findViewById(R.id.btnViewCart);

        viewCartButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            CartActivity.class
                    );

            startActivity(intent);
        });

        // Hamburger Menu
        Button menuButton =
                findViewById(R.id.btnMenu);

        menuButton.setOnClickListener(v -> {

            PopupMenu popupMenu =
                    new PopupMenu(
                            MainActivity.this,
                            menuButton
                    );

            SharedPreferences accountPreferences =
                    getSharedPreferences(
                            "MealGoAccount",
                            MODE_PRIVATE
                    );

            boolean isLoggedIn =
                    accountPreferences.getBoolean(
                            "isLoggedIn",
                            false
                    );

            popupMenu.getMenu().add("Home");

            if (isLoggedIn) {

                popupMenu.getMenu().add("My Account");
                popupMenu.getMenu().add("My Orders");
                popupMenu.getMenu().add("Logout");

            } else {

                popupMenu.getMenu().add("Login");
                popupMenu.getMenu().add("My Orders");
            }

            popupMenu.getMenu().add("About");

            popupMenu.setOnMenuItemClickListener(
                    new PopupMenu.OnMenuItemClickListener() {

                        @Override
                        public boolean onMenuItemClick(
                                MenuItem item) {

                            String selectedItem =
                                    item.getTitle().toString();

                            if (selectedItem.equals("Home")) {

                                Toast.makeText(
                                        MainActivity.this,
                                        "You are already on Home",
                                        Toast.LENGTH_SHORT
                                ).show();

                            } else if (
                                    selectedItem.equals("Login")) {

                                Intent intent =
                                        new Intent(
                                                MainActivity.this,
                                                LoginActivity.class
                                        );

                                startActivity(intent);

                            } else if (
                                    selectedItem.equals("My Account")) {

                                String name =
                                        accountPreferences.getString(
                                                "name",
                                                ""
                                        );

                                String username =
                                        accountPreferences.getString(
                                                "username",
                                                ""
                                        );

                                Toast.makeText(
                                        MainActivity.this,
                                        "Name: " + name +
                                                "\nUsername: " + username,
                                        Toast.LENGTH_LONG
                                ).show();

                            } else if (
                                    selectedItem.equals("Logout")) {

                                accountPreferences.edit()
                                        .putBoolean(
                                                "isLoggedIn",
                                                false
                                        )
                                        .apply();

                                Toast.makeText(
                                        MainActivity.this,
                                        "Logged out successfully",
                                        Toast.LENGTH_SHORT
                                ).show();

                            } else if (
                                    selectedItem.equals("My Orders")) {

                                Toast.makeText(
                                        MainActivity.this,
                                        "My Orders coming soon",
                                        Toast.LENGTH_SHORT
                                ).show();

                            } else if (
                                    selectedItem.equals("About")) {

                                Toast.makeText(
                                        MainActivity.this,
                                        "MealGo - Your meals, your way.",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }

                            return true;
                        }
                    });

            popupMenu.show();
        });
    }
}