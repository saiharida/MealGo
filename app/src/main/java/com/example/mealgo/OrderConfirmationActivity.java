package com.example.mealgo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);

        TextView passengerName =
                findViewById(R.id.tvPassengerName);

        TextView pnr =
                findViewById(R.id.tvPNR);

        TextView coach =
                findViewById(R.id.tvCoach);

        TextView seat =
                findViewById(R.id.tvSeat);

        TextView orderTotal =
                findViewById(R.id.tvOrderTotal);

        TextView orderId =
                findViewById(R.id.tvOrderId);

        Button backHomeButton =
                findViewById(R.id.btnBackHomeConfirmation);

        String name =
                getIntent().getStringExtra("passengerName");

        String pnrNumber =
                getIntent().getStringExtra("pnr");

        String coachNumber =
                getIntent().getStringExtra("coach");

        String seatNumber =
                getIntent().getStringExtra("seat");

        passengerName.setText(
                "Passenger: " + name
        );

        pnr.setText(
                "PNR: " + pnrNumber
        );

        coach.setText(
                "Coach: " + coachNumber
        );

        seat.setText(
                "Seat / Berth: " + seatNumber
        );

        // Get the total from cart
        android.content.SharedPreferences preferences =
                getSharedPreferences(
                        "MealGoCart",
                        MODE_PRIVATE
                );

        int total = 0;

        if (preferences.getBoolean(
                "chicken_biriyani", false)) {

            int quantity =
                    preferences.getInt(
                            "chicken_biriyani_quantity",
                            1
                    );

            total += 180 * quantity;
        }

        if (preferences.getBoolean(
                "chicken_fried_rice", false)) {

            int quantity =
                    preferences.getInt(
                            "chicken_fried_rice_quantity",
                            1
                    );

            total += 150 * quantity;
        }

        if (preferences.getBoolean(
                "veg_meals", false)) {

            int quantity =
                    preferences.getInt(
                            "veg_meals_quantity",
                            1
                    );

            total += 120 * quantity;
        }

        orderTotal.setText(
                "Total: ₹" + total
        );

        // Generate a dynamic Order ID
        String orderNumber =
                "MG" + (100000 + (int) (Math.random() * 900000));

        orderId.setText(
                "Order ID: " + orderNumber
        );

        // Clear cart after successful order
        preferences.edit()
                .clear()
                .apply();

        backHomeButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            OrderConfirmationActivity.this,
                            MainActivity.class
                    );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
            finish();
        });
    }
}
