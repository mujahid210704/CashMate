package com.example.cashmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView txtNama, txtEmail;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtNama = findViewById(R.id.txtNama);
        txtEmail = findViewById(R.id.txtEmail);
        btnLogout = findViewById(R.id.btnLogout);

        SharedPreferences sp =
                getSharedPreferences(
                        "CashMate",
                        MODE_PRIVATE
                );

        txtNama.setText(
                sp.getString(
                        "nama",
                        "Pengguna"
                )
        );

        txtEmail.setText(
                sp.getString(
                        "email",
                        "-"
                )
        );

        btnLogout.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            ProfileActivity.this,
                            LoginActivity.class
                    )
            );

            finish();

        });
    }
}