package com.example.cashmate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        listView = findViewById(R.id.listTransaksi);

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

        ArrayList<String> data =
                new ArrayList<>();

        if(!history.isEmpty()){

            String[] transaksi =
                    history.split("\n");

            for(String item : transaksi){

                if(!item.trim().isEmpty()){

                    data.add(item);

                }

            }

        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        R.layout.item_history,
                        R.id.txtHistory,
                        data
                );
        listView.setAdapter(adapter);
    }
}