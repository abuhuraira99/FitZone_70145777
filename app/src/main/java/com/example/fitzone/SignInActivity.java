package com.example.fitzone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Task 3: the member signs in with the email and password
 * that Sign Up sent here with putExtra().
 */
public class SignInActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;

    // The account created on the Sign Up screen (null until someone signs up)
    private String savedName, savedSapId, savedEmail, savedPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnSignIn = findViewById(R.id.btnSignIn);
        TextView tvSignUp = findViewById(R.id.tvSignUp);

        // Read the account sent by Sign Up
        Intent intent = getIntent();
        savedName = intent.getStringExtra("name");
        savedSapId = intent.getStringExtra("sapId");
        savedEmail = intent.getStringExtra("email");
        savedPassword = intent.getStringExtra("password");

        btnSignIn.setOnClickListener(v -> signIn());

        // "New member? Sign Up" opens the Sign Up screen
        tvSignUp.setOnClickListener(v ->
                startActivity(new Intent(SignInActivity.this, SignUpActivity.class)));
    }

    private void signIn() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (savedEmail == null) {
            // Nobody has signed up yet
            Toast.makeText(this, "Please sign up first", Toast.LENGTH_SHORT).show();
        } else if (email.equals(savedEmail) && password.equals(savedPassword)) {
            // Correct details: open the main screen and pass the member's data
            Intent intent = new Intent(SignInActivity.this, MainActivity.class);
            intent.putExtra("name", savedName);
            intent.putExtra("sapId", savedSapId);
            intent.putExtra("email", savedEmail);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
        }
    }
}
