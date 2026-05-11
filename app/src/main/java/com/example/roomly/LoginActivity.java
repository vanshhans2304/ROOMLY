package com.example.roomly;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import com.google.android.material.button.MaterialButtonToggleGroup;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private MaterialButtonToggleGroup toggleRole;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);
        etEmail = findViewById(R.id.et_login_email);
        etPassword = findViewById(R.id.et_login_password);
        toggleRole = findViewById(R.id.toggle_role_selection);
        MaterialButton btnLogin = findViewById(R.id.btn_login);
        TextView tvGoToSignup = findViewById(R.id.tv_go_to_signup);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            boolean isAdminSelected = toggleRole.getCheckedButtonId() == R.id.btn_admin_role;

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                String role = isAdminSelected ? "admin" : "user";
                if (dbHelper.checkUser(email, password, role)) {
                    Toast.makeText(this, role.toUpperCase() + " Login Successful", Toast.LENGTH_SHORT).show();
                    Intent intent = role.equals("admin") ?
                            new Intent(LoginActivity.this, AdminPanelActivity.class) :
                            new Intent(LoginActivity.this, UserPanelActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Invalid " + role + " Credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvGoToSignup.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, SignupActivity.class));
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
