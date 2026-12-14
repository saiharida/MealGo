package com.example.mealgo;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {

    private LinearLayout cartContainer;
    private TextView emptyText;
    private TextView totalText;

    private android.content.SharedPreferences preferences;
    private android.content.SharedPreferences accountPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartContainer =
                findViewById(R.id.cartContainer);

        emptyText =
                findViewById(R.id.tvCartEmpty);

        totalText =
                findViewById(R.id.tvTotal);

        preferences =
                getSharedPreferences(
                        "MealGoCart",
                        MODE_PRIVATE
                );

        accountPreferences =
                getSharedPreferences(
                        "MealGoAccount",
                        MODE_PRIVATE
                );

        Button backHomeButton =
                findViewById(R.id.btnBackHome);

        backHomeButton.setOnClickListener(v -> finish());

        Button clearCartButton =
                findViewById(R.id.btnClearCart);

        clearCartButton.setOnClickListener(v -> {

            preferences.edit()
                    .clear()
                    .apply();

            loadCart();
        });

        Button checkoutButton =
                findViewById(R.id.btnCheckout);

        checkoutButton.setOnClickListener(v -> {

            boolean isLoggedIn =
                    accountPreferences.getBoolean(
                            "isLoggedIn",
                            false
                    );

            if (!isLoggedIn) {

                Toast.makeText(
                        CartActivity.this,
                        "Login to place order",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent =
                        new Intent(
                                CartActivity.this,
                                LoginActivity.class
                        );

                intent.putExtra(
                        "fromCheckout",
                        true
                );

                startActivity(intent);

            } else {

                Intent intent =
                        new Intent(
                                CartActivity.this,
                                CheckoutActivity.class
                        );

                startActivity(intent);
            }
        });

        loadCart();
    }

    private void loadCart() {

        cartContainer.removeAllViews();

        boolean biriyani =
                preferences.getBoolean(
                        "chicken_biriyani",
                        false
                );

        boolean friedRice =
                preferences.getBoolean(
                        "chicken_fried_rice",
                        false
                );

        boolean vegMeals =
                preferences.getBoolean(
                        "veg_meals",
                        false
                );

        if (biriyani) {
            addMealToCart(
                    "chicken_biriyani",
                    "Chicken Biriyani",
                    180
            );
        }

        if (friedRice) {
            addMealToCart(
                    "chicken_fried_rice",
                    "Chicken Fried Rice",
                    150
            );
        }

        if (vegMeals) {
            addMealToCart(
                    "veg_meals",
                    "Veg Meals",
                    120
            );
        }

        updateCartTotal();

        boolean cartIsEmpty =
                !biriyani &&
                        !friedRice &&
                        !vegMeals;

        if (cartIsEmpty) {
            emptyText.setVisibility(
                    TextView.VISIBLE
            );
        } else {
            emptyText.setVisibility(
                    TextView.GONE
            );
        }
    }

    private void addMealToCart(
            String mealKey,
            String mealName,
            int price) {

        LinearLayout cartItem =
                (LinearLayout)
                        LayoutInflater.from(this)
                                .inflate(
                                        R.layout.item_cart,
                                        cartContainer,
                                        false
                                );

        TextView mealNameText =
                cartItem.findViewById(
                        R.id.tvCartMealName
                );

        TextView mealPriceText =
                cartItem.findViewById(
                        R.id.tvCartMealPrice
                );

        TextView quantityText =
                cartItem.findViewById(
                        R.id.tvQuantity
                );

        Button plusButton =
                cartItem.findViewById(
                        R.id.btnPlus
                );

        Button minusButton =
                cartItem.findViewById(
                        R.id.btnMinus
                );

        mealNameText.setText(mealName);
        mealPriceText.setText("₹" + price);

        int savedQuantity =
                preferences.getInt(
                        mealKey + "_quantity",
                        1
                );

        quantityText.setText(
                String.valueOf(savedQuantity)
        );

        plusButton.setOnClickListener(v -> {

            int quantity =
                    Integer.parseInt(
                            quantityText
                                    .getText()
                                    .toString()
                    );

            quantity++;

            quantityText.setText(
                    String.valueOf(quantity)
            );

            preferences.edit()
                    .putInt(
                            mealKey + "_quantity",
                            quantity
                    )
                    .apply();

            updateCartTotal();
        });

        minusButton.setOnClickListener(v -> {

            int quantity =
                    Integer.parseInt(
                            quantityText
                                    .getText()
                                    .toString()
                    );

            if (quantity > 1) {

                quantity--;

                quantityText.setText(
                        String.valueOf(quantity)
                );

                preferences.edit()
                        .putInt(
                                mealKey + "_quantity",
                                quantity
                        )
                        .apply();

                updateCartTotal();

            } else {

                preferences.edit()
                        .putBoolean(
                                mealKey,
                                false
                        )
                        .remove(
                                mealKey + "_quantity"
                        )
                        .apply();

                loadCart();
            }
        });

        cartContainer.addView(cartItem);
    }

    private void updateCartTotal() {

        int total = 0;

        for (int i = 0;
             i < cartContainer.getChildCount();
             i++) {

            LinearLayout cartItem =
                    (LinearLayout)
                            cartContainer.getChildAt(i);

            TextView priceText =
                    cartItem.findViewById(
                            R.id.tvCartMealPrice
                    );

            TextView quantityText =
                    cartItem.findViewById(
                            R.id.tvQuantity
                    );

            String priceString =
                    priceText.getText()
                            .toString()
                            .replace("₹", "");

            int price =
                    Integer.parseInt(priceString);

            int quantity =
                    Integer.parseInt(
                            quantityText
                                    .getText()
                                    .toString()
                    );

            total += price * quantity;
        }

        totalText.setText(
                "Total: ₹" + total
        );
    }
}