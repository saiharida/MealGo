package com.example.mealgo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateAccountActivity extends AppCompatActivity {

    private EditText name;
    private EditText username;
    private EditText phone;
    private EditText password;
    private EditText confirmPassword;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        name = findViewById(R.id.etName);
        username = findViewById(R.id.etUsername);
        phone = findViewById(R.id.etPhone);
        password = findViewById(R.id.etPassword);
        confirmPassword = findViewById(R.id.etConfirmPassword);

        Button createAccountButton =
                findViewById(R.id.btnCreateAccount);

        preferences =
                getSharedPreferences(
                        "MealGoAccount",
                        MODE_PRIVATE
                );

        createAccountButton.setOnClickListener(v -> {

            String nameText =
                    name.getText().toString().trim();

            String usernameText =
                    username.getText().toString().trim();

            String phoneText =
                    phone.getText().toString().trim();

            String passwordText =
                    password.getText().toString();

            String confirmPasswordText =
                    confirmPassword.getText().toString();

            if (nameText.isEmpty()) {
                name.setError("Please enter your name");
                name.requestFocus();
                return;
            }

            if (usernameText.isEmpty()) {
                username.setError("Please enter a username");
                username.requestFocus();
                return;
            }

            if (phoneText.isEmpty()) {
                phone.setError("Please enter your phone number");
                phone.requestFocus();
                return;
            }

            if (phoneText.length() != 10) {
                phone.setError("Please enter a valid 10-digit phone number");
                phone.requestFocus();
                return;
            }

            if (passwordText.isEmpty()) {
                password.setError("Please enter a password");
                password.requestFocus();
                return;
            }

            if (confirmPasswordText.isEmpty()) {
                confirmPassword.setError(
                        "Please confirm your password"
                );
                confirmPassword.requestFocus();
                return;
            }

            if (!passwordText.equals(confirmPasswordText)) {
                confirmPassword.setError(
                        "Passwords do not match"
                );
                confirmPassword.requestFocus();
                return;
            }

            preferences.edit()
                    .putString("name", nameText)
                    .putString("username", usernameText)
                    .putString("phone", phoneText)
                    .putString("password", passwordText)
                    .putBoolean("isLoggedIn", false)
                    .apply();

            Toast.makeText(
                    CreateAccountActivity.this,
                    "Account created successfully",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent =
                    new Intent(
                            CreateAccountActivity.this,
                            LoginActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}