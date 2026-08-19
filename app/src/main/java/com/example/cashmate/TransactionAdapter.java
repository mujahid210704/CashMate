package com.example.cashmate;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class TransactionAdapter
        extends ArrayAdapter<Transaction> {

    Activity context;
    List<Transaction> list;

    public TransactionAdapter(
            Activity context,
            List<Transaction> list) {

        super(
                context,
                R.layout.item_transaksi,
                list
        );

        this.context = context;
        this.list = list;
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent) {

        LayoutInflater inflater =
                context.getLayoutInflater();

        View row =
                inflater.inflate(
                        R.layout.item_transaksi,
                        null,
                        true
                );

        TextView txtNama =
                row.findViewById(
                        R.id.txtNama
                );

        TextView txtNominal =
                row.findViewById(
                        R.id.txtNominal
                );

        Transaction t =
                list.get(position);

        txtNama.setText(
                t.getNama()
        );

        txtNominal.setText(
                "Rp " + t.getNominal()
        );

        return row;
    }
}