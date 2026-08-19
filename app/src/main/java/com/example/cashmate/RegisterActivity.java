package com.example.cashmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etNama, etEmail, etPassword, etKonfirmasi;
    Button btnDaftar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etKonfirmasi = findViewById(R.id.etKonfirmasi);

        btnDaftar = findViewById(R.id.btnDaftar);

        btnDaftar.setOnClickListener(v -> {

            String nama =
                    etNama.getText().toString();

            String email =
                    etEmail.getText().toString();

            String password =
                    etPassword.getText().toString();

            String konfirmasi =
                    etKonfirmasi.getText().toString();

            if(nama.isEmpty() ||
                    email.isEmpty() ||
                    password.isEmpty() ||
                    konfirmasi.isEmpty()) {

                Toast.makeText(
                        this,
                        "Semua data harus diisi",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!password.equals(konfirmasi)) {

                Toast.makeText(
                        this,
                        "Password tidak cocok",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            SharedPreferences sp =
                    getSharedPreferences(
                            "CashMate",
                            MODE_PRIVATE
                    );

            SharedPreferences.Editor editor =
                    sp.edit();

            editor.putString(
                    "nama",
                    nama
            );

            editor.putString(
                    "email",
                    email
            );

            editor.putString(
                    "password",
                    password
            );

            editor.apply();

            Toast.makeText(
                    this,
                    "Pendaftaran berhasil",
                    Toast.LENGTH_SHORT
            ).show();

            startActivity(
                    new Intent(
                            RegisterActivity.this,
                            LoginActivity.class
                    )
            );

            finish();

        });

    }
}