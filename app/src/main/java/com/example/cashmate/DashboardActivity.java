package com.example.cashmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    ImageView btnTambah;
    ImageView btnHome;
    ImageView btnHistory;
    ImageView btnProfil;

    TextView txtNamaUser;
    TextView txtBalance;
    TextView txtIncome;
    TextView txtExpense;
    TextView txtLastTransaction;

    LineChart lineChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnTambah = findViewById(R.id.btnTambah);
        btnHome = findViewById(R.id.btnHome);
        btnHistory = findViewById(R.id.btnHistory);
        btnProfil = findViewById(R.id.btnProfil);

        txtNamaUser = findViewById(R.id.txtNamaUser);
        txtBalance = findViewById(R.id.txtBalance);
        txtIncome = findViewById(R.id.txtIncome);
        txtExpense = findViewById(R.id.txtExpense);
        txtLastTransaction = findViewById(R.id.txtLastTransaction);

        lineChart = findViewById(R.id.lineChart);

        loadData();
        loadChart();

        btnTambah.setOnClickListener(v -> {
            startActivity(
                    new Intent(
                            DashboardActivity.this,
                            AddTransactionActivity.class
                    )
            );
        });

        btnHistory.setOnClickListener(v -> {
            startActivity(
                    new Intent(
                            DashboardActivity.this,
                            HistoryActivity.class
                    )
            );
        });

        btnProfil.setOnClickListener(v -> {
            startActivity(
                    new Intent(
                            DashboardActivity.this,
                            ProfileActivity.class
                    )
            );
        });

        btnHome.setOnClickListener(v -> {

        });
    }

    private String rupiah(int angka){

        DecimalFormat format =
                new DecimalFormat("#,###");

        return "Rp " +
                format.format(angka)
                        .replace(',', '.');
    }

    private void loadData(){

        SharedPreferences sp =
                getSharedPreferences(
                        "CashMate",
                        MODE_PRIVATE
                );

        String nama =
                sp.getString(
                        "nama",
                        "Pengguna"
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

        txtNamaUser.setText(
                "Halo, " + nama + " 👋"
        );

        txtBalance.setText(
                rupiah(saldo)
        );

        txtIncome.setText(
                rupiah(pemasukan)
        );

        txtExpense.setText(
                rupiah(pengeluaran)
        );

        if(!history.isEmpty()){

            String[] data =
                    history.split("\n");

            for(int i = data.length - 1; i >= 0; i--){

                if(!data[i].trim().isEmpty()){

                    txtLastTransaction.setText(
                            data[i]
                    );

                    break;
                }
            }

        }else{

            txtLastTransaction.setText(
                    "Belum ada transaksi"
            );
        }
    }

    private void loadChart(){

        SharedPreferences sp =
                getSharedPreferences(
                        "CashMate",
                        MODE_PRIVATE
                );

        String grafik =
                sp.getString(
                        "grafik",
                        ""
                );

        ArrayList<Entry> naik =
                new ArrayList<>();

        ArrayList<Entry> turun =
                new ArrayList<>();

        if(!grafik.isEmpty()){

            String[] data =
                    grafik.split(",");

            for(int i = 1; i < data.length; i++){

                try{

                    float sekarang =
                            Float.parseFloat(
                                    data[i]
                            );

                    float sebelumnya =
                            Float.parseFloat(
                                    data[i - 1]
                            );

                    if(sekarang >= sebelumnya){

                        naik.add(
                                new Entry(
                                        i,
                                        sekarang
                                )
                        );

                    }else{

                        turun.add(
                                new Entry(
                                        i,
                                        sekarang
                                )
                        );

                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }

        LineDataSet dsNaik =
                new LineDataSet(
                        naik,
                        "Pemasukan"
                );

        dsNaik.setColor(
                android.graphics.Color.GREEN
        );

        dsNaik.setCircleColor(
                android.graphics.Color.GREEN
        );

        LineDataSet dsTurun =
                new LineDataSet(
                        turun,
                        "Pengeluaran"
                );

        dsTurun.setColor(
                android.graphics.Color.RED
        );

        dsTurun.setCircleColor(
                android.graphics.Color.RED
        );

        LineData lineData =
                new LineData(
                        dsNaik,
                        dsTurun
                );

        lineChart.setData(
                lineData
        );
        String[] tanggal = {
                "01/06/26",
                "02/06/26",
                "03/06/26",
                "04/06/26",
                "05/06/26",
                "06/06/26",
                "07/06/26",
                "08/06/26",
                "09/06/26",
                "10/06/26",
                "11/06/26",
                "12/06/26",
                "13/06/26",
                "14/06/26",
                "15/06/26",
                "16/06/26",
                "17/06/26",
                "18/06/26",
                "19/06/26",
                "20/06/26",
                "21/06/26",
                "22/06/26",
                "23/06/26",
                "24/06/26",
                "25/06/26",
                "26/06/26",
                "27/06/26",
                "28/06/26",
                "29/06/26",
                "30/06/26",
        };

        lineChart.getXAxis().setValueFormatter(
                new IndexAxisValueFormatter(tanggal)
        );

        lineChart.getXAxis().setGranularity(1f);


        lineChart.invalidate();
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadData();

        SharedPreferences sp =
                getSharedPreferences(
                        "CashMate",
                        MODE_PRIVATE
                );

        String history =
                sp.getString(
                        "history",
                        ""
                );

        ArrayList<Entry> entries =
                new ArrayList<>();

        int saldo = 0;

        entries.add(
                new Entry(
                        0,
                        saldo
                )
        );

        if(!history.isEmpty()){

            String[] data =
                    history.split("\n");

            int index = 1;

            for(String item : data){

                if(item.contains("Pemasukan")){

                    String angka =
                            item.replaceAll("[^0-9]", "");

                    if(!angka.isEmpty()){

                        saldo += Integer.parseInt(angka);

                        entries.add(
                                new Entry(
                                        index++,
                                        saldo
                                )
                        );
                    }

                }else if(item.contains("Pengeluaran")){

                    String angka =
                            item.replaceAll("[^0-9]", "");

                    if(!angka.isEmpty()){

                        saldo -= Integer.parseInt(angka);

                        entries.add(
                                new Entry(
                                        index++,
                                        saldo
                                )
                        );
                    }
                }
            }
        }

        LineDataSet dataSet =
                new LineDataSet(
                        entries,
                        "Saldo"
                );

        dataSet.setColor(
                android.graphics.Color.BLUE
        );

        dataSet.setLineWidth(3f);

        dataSet.setCircleRadius(4f);

        lineChart.setData(
                new LineData(dataSet)
        );

        lineChart.invalidate();
    }
}