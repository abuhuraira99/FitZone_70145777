package com.example.fitzone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Task 2: a new member registers here.
 * Every field is checked, then the account is sent back to Sign In.
 */
public class SignUpActivity extends AppCompatActivity {

    private EditText etName, etSapId, etEmail, etPassword, etConfirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName = findViewById(R.id.etName);
        etSapId = findViewById(R.id.etSapId);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        Button btnSignUp = findViewById(R.id.btnSignUp);

        btnSignUp.setOnClickListener(v -> signUp());
    }

    private void signUp() {
        // Read what the user typed (trim removes extra spaces)
        String name = etName.getText().toString().trim();
        String sapId = etSapId.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        // Check every field and mark each problem with setError()
        boolean isValid = true;

        if (name.isEmpty()) {
            etName.setError("Please enter your full name");
            isValid = false;
        }

        if (sapId.isEmpty()) {
            etSapId.setError("Please enter your SAP ID");
            isValid = false;
        } else if (sapId.length() != 8) {
            etSapId.setError("SAP ID must be exactly 8 digits");
            isValid = false;
        }

        if (email.isEmpty()) {
            etEmail.setError("Please enter your email");
            isValid = false;
        }

        if (password.isEmpty()) {
            etPassword.setError("Please enter a password");
            isValid = false;
        }

        if (confirmPassword.isEmpty()) {
            etConfirmPassword.setError("Please confirm your password");
            isValid = false;
        } else if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            isValid = false;
        }

        if (!isValid) {
            return; // stay on this screen until everything is correct
        }

        // Everything is correct: send the new account to Sign In
        Intent intent = new Intent(SignUpActivity.this, SignInActivity.class);
        intent.putExtra("name", name);
        intent.putExtra("sapId", sapId);
        intent.putExtra("email", email);
        intent.putExtra("password", password);
        // Reuse the Sign In screen that is already open instead of stacking a second one
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);

        Toast.makeText(this, "Account created", Toast.LENGTH_SHORT).show();
        finish();
    }
}
