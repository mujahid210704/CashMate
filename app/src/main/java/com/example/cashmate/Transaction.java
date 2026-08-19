package com.example.cashmate;

public class Transaction {

    String nama;
    int nominal;
    String jenis;
    String kategori;

    public Transaction(
            String nama,
            int nominal,
            String jenis,
            String kategori) {

        this.nama = nama;
        this.nominal = nominal;
        this.jenis = jenis;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public int getNominal() {
        return nominal;
    }

    public String getJenis() {
        return jenis;
    }

    public String getKategori() {
        return kategori;
    }
}