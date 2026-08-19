package com.example.cashmate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GrafikActivity extends AppCompatActivity {

    ProgressBar progressIncome, progressExpense;
    TextView txtIncomeGrafik, txtExpenseGrafik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grafik);

        progressIncome = findViewById(R.id.progressIncome);
        progressExpense = findViewById(R.id.progressExpense);

        txtIncomeGrafik = findViewById(R.id.txtIncomeGrafik);
        txtExpenseGrafik = findViewById(R.id.txtExpenseGrafik);

        SharedPreferences sp =
                getSharedPreferences(
                        "CashMate",
                        MODE_PRIVATE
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

        txtIncomeGrafik.setText(
                "Rp " + pemasukan
        );

        txtExpenseGrafik.setText(
                "Rp " + pengeluaran
        );

        int total =
                pemasukan + pengeluaran;

        if(total > 0){

            progressIncome.setProgress(
                    pemasukan * 100 / total
            );

            progressExpense.setProgress(
                    pengeluaran * 100 / total
            );

        }
    }
}