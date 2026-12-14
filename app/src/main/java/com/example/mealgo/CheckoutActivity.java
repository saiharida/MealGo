package com.example.mealgo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    private TextView checkoutTotalText;

    private SharedPreferences cartPreferences;
    private SharedPreferences accountPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        checkoutTotalText =
                findViewById(R.id.tvCheckoutTotal);

        cartPreferences =
                getSharedPreferences(
                        "MealGoCart",
                        MODE_PRIVATE
                );

        accountPreferences =
                getSharedPreferences(
                        "MealGoAccount",
                        MODE_PRIVATE
                );

        calculateTotal();

        EditText pnr =
                findViewById(R.id.etPNR);

        EditText coach =
                findViewById(R.id.etCoach);

        EditText seat =
                findViewById(R.id.etSeat);

        Button placeOrderButton =
                findViewById(R.id.btnPlaceOrder);

        placeOrderButton.setOnClickListener(v -> {

            if (pnr.getText().toString().trim().isEmpty()) {

                pnr.setError(
                        "Please enter PNR number"
                );

                pnr.requestFocus();
                return;
            }

            if (coach.getText().toString().trim().isEmpty()) {

                coach.setError(
                        "Please enter coach number"
                );

                coach.requestFocus();
                return;
            }

            if (seat.getText().toString().trim().isEmpty()) {

                seat.setError(
                        "Please enter seat number"
                );

                seat.requestFocus();
                return;
            }

            String passengerName =
                    accountPreferences.getString(
                            "name",
                            ""
                    );

            Intent intent =
                    new Intent(
                            CheckoutActivity.this,
                            OrderConfirmationActivity.class
                    );

            intent.putExtra(
                    "passengerName",
                    passengerName
            );

            intent.putExtra(
                    "pnr",
                    pnr.getText().toString().trim()
            );

            intent.putExtra(
                    "coach",
                    coach.getText().toString().trim()
            );

            intent.putExtra(
                    "seat",
                    seat.getText().toString().trim()
            );

            startActivity(intent);
            finish();
        });
    }

    private void calculateTotal() {

        int total = 0;

        boolean biriyani =
                cartPreferences.getBoolean(
                        "chicken_biriyani",
                        false
                );

        boolean friedRice =
                cartPreferences.getBoolean(
                        "chicken_fried_rice",
                        false
                );

        boolean vegMeals =
                cartPreferences.getBoolean(
                        "veg_meals",
                        false
                );

        if (biriyani) {

            int quantity =
                    cartPreferences.getInt(
                            "chicken_biriyani_quantity",
                            1
                    );

            total += 180 * quantity;
        }

        if (friedRice) {

            int quantity =
                    cartPreferences.getInt(
                            "chicken_fried_rice_quantity",
                            1
                    );

            total += 150 * quantity;
        }

        if (vegMeals) {

            int quantity =
                    cartPreferences.getInt(
                            "veg_meals_quantity",
                            1
                    );

            total += 120 * quantity;
        }

        checkoutTotalText.setText(
                "Total: ₹" + total
        );
    }
}