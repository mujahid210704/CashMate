package com.example.cashmate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class AddTransactionActivity extends AppCompatActivity {

    EditText etNama, etNominal;
    RadioButton rbMasuk, rbKeluar;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        etNama = findViewById(R.id.etNama);
        etNominal = findViewById(R.id.etNominal);

        rbMasuk = findViewById(R.id.rbMasuk);
        rbKeluar = findViewById(R.id.rbKeluar);

        btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> {

            String nama =
                    etNama.getText().toString().trim();

            String nominalText =
                    etNominal.getText().toString().trim();

            if (nama.isEmpty() || nominalText.isEmpty()) {

                Toast.makeText(
                        this,
                        "Lengkapi data terlebih dahulu",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int nominal =
                    Integer.parseInt(nominalText);

            SharedPreferences sp =
                    getSharedPreferences(
                            "CashMate",
                            MODE_PRIVATE
                    );

            int saldo =
                    sp.getInt(
                            "saldo",
                            0
                    );

            int pemasukan =
                    sp.getInt(
                            "pemasukan",
                            0
                    );

            int pengeluaran =
                    sp.getInt(
                            "pengeluaran",
                            0
                    );

            String history =
                    sp.getString(
                            "history",
                            ""
                    );

            String jenis;

            if (rbMasuk.isChecked()) {

                jenis = "Pemasukan";

                saldo += nominal;
                pemasukan += nominal;

            } else {

                jenis = "Pengeluaran";

                saldo -= nominal;
                pengeluaran += nominal;
            }

            history += nama +
                    " | " +
                    jenis +
                    " | " +
                    rupiah(nominal) +
                    "\n";

            sp.edit()
                    .putInt("saldo", saldo)
                    .putInt("pemasukan", pemasukan)
                    .putInt("pengeluaran", pengeluaran)
                    .putString("history", history)
                    .apply();

            Toast.makeText(
                    this,
                    "Transaksi berhasil disimpan",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }

    private String rupiah(int angka) {

        DecimalFormat format =
                new DecimalFormat("#,###");

        return "Rp " +
                format.format(angka)
                        .replace(',', '.');
    }
}