package com.example.athlomart;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class LoginActivity extends AppCompatActivity {

    TextView goSignup;
    MaterialButton loginBtn;

    EditText emailField, passwordField;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DatabaseHelper(this);

        goSignup = findViewById(R.id.goSignup);
        loginBtn = findViewById(R.id.loginBtn);
        emailField = findViewById(R.id.email);
        passwordField = findViewById(R.id.password);

        goSignup.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, SignupActivity.class))
        );

        loginBtn.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {

        String email = emailField.getText().toString().trim();
        String password = passwordField.getText().toString().trim();

        if (email.isEmpty()) {
            emailField.setError("Enter Email");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailField.setError("Invalid Email");
            return;
        }

        if (password.isEmpty()) {
            passwordField.setError("Enter Password");
            return;
        }

        boolean valid = db.loginUser(email, password);

        if (valid) {

            String username = db.getUserName(email);

            // Store user details in SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("UserSession", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("email", email);
            editor.putString("username", username);
            editor.putBoolean("isLoggedIn", true);
            editor.apply();

            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);

            finish();

        } else {

            Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
        }
    }
}