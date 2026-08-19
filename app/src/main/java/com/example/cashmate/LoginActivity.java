package com.example.cashmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnDaftar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnDaftar = findViewById(R.id.btnDaftar);

        btnLogin.setOnClickListener(v -> {

            String email =
                    etEmail.getText().toString();

            String password =
                    etPassword.getText().toString();

            SharedPreferences sp =
                    getSharedPreferences(
                            "CashMate",
                            MODE_PRIVATE
                    );

            String savedEmail =
                    sp.getString(
                            "email",
                            ""
                    );

            String savedPassword =
                    sp.getString(
                            "password",
                            ""
                    );

            if(email.equals(savedEmail)
                    &&
                    password.equals(savedPassword)) {

                Toast.makeText(
                        this,
                        "Login Berhasil",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                LoginActivity.this,
                                DashboardActivity.class
                        )
                );

                finish();

            }

             else {

                Toast.makeText(
                        this,
                        "Email atau Password salah",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        btnDaftar.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class
                    )
            );

        });

    }
}