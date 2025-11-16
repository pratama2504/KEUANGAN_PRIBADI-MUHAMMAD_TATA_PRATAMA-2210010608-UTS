package com.mycompany.aplikasikeuangan;

import java.time.LocalDate;

/**
 * Representasi data transaksi.
 * Menggunakan OOP dengan enkapsulasi dan tipe data yang sesuai.
 */
public class Transaksi {

    // Enum jenis transaksi
    public enum JenisTransaksi {
        PEMASUKAN,
        PENGELUARAN
    }

    private LocalDate tanggal;
    private JenisTransaksi jenis;
    private double jumlah;
    private String deskripsi;

    // Constructor
    public Transaksi(LocalDate tanggal, JenisTransaksi jenis, double jumlah, String deskripsi) {
        this.tanggal = tanggal;
        this.jenis = jenis;
        this.jumlah = jumlah;
        this.deskripsi = deskripsi;
    }

    // Getter dan Setter
    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public JenisTransaksi getJenis() {
        return jenis;
    }

    public void setJenis(JenisTransaksi jenis) {
        this.jenis = jenis;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
