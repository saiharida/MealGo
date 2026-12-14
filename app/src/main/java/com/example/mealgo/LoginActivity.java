package com.example.mealgo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText username;
    private EditText password;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        username =
                findViewById(R.id.etUsername);

        password =
                findViewById(R.id.etPassword);

        Button loginButton =
                findViewById(R.id.btnLogin);

        Button createAccountButton =
                findViewById(R.id.btnCreateAccount);

        preferences =
                getSharedPreferences(
                        "MealGoAccount",
                        MODE_PRIVATE
                );

        loginButton.setOnClickListener(v -> {

            String usernameText =
                    username.getText()
                            .toString()
                            .trim();

            String passwordText =
                    password.getText()
                            .toString();

            if (usernameText.isEmpty()) {
                username.setError(
                        "Please enter your username"
                );
                username.requestFocus();
                return;
            }

            if (passwordText.isEmpty()) {
                password.setError(
                        "Please enter your password"
                );
                password.requestFocus();
                return;
            }

            String savedUsername =
                    preferences.getString(
                            "username",
                            ""
                    );

            String savedPassword =
                    preferences.getString(
                            "password",
                            ""
                    );

            if (usernameText.equals(savedUsername)
                    && passwordText.equals(savedPassword)) {

                // Save login status
                preferences.edit()
                        .putBoolean(
                                "isLoggedIn",
                                true
                        )
                        .apply();

                Toast.makeText(
                        LoginActivity.this,
                        "Login successful",
                        Toast.LENGTH_SHORT
                ).show();

                boolean fromCheckout =
                        getIntent().getBooleanExtra(
                                "fromCheckout",
                                false
                        );

                if (fromCheckout) {

                    Intent intent =
                            new Intent(
                                    LoginActivity.this,
                                    CheckoutActivity.class
                            );

                    startActivity(intent);
                }

                finish();

            } else {

                Toast.makeText(
                        LoginActivity.this,
                        "Invalid username or password",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        createAccountButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            CreateAccountActivity.class
                    );

            startActivity(intent);
        });
    }
}