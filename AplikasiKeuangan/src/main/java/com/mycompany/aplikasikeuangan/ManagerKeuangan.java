package com.mycompany.aplikasikeuangan;

import com.mycompany.aplikasikeuangan.Transaksi;
import java.util.ArrayList;
import java.util.List;
/**
 * Kelas untuk mengelola semua transaksi menggunakan ArrayList.
 * Berisi fungsi CRUD: tambah, ubah, hapus, dan ambil semua data.
 */
public class ManagerKeuangan {

    private ArrayList<Transaksi> daftarTransaksi;

    public ManagerKeuangan() {
        daftarTransaksi = new ArrayList<>();
    }

    // CREATE
    public void tambahTransaksi(Transaksi t) {
        daftarTransaksi.add(t);
        System.out.println("Transaksi berhasil ditambahkan!");
    }

    // UPDATE
    public void ubahTransaksi(int index, Transaksi tBaru) {
        if (index >= 0 && index < daftarTransaksi.size()) {
            daftarTransaksi.set(index, tBaru);
            System.out.println("Transaksi berhasil diubah!");
        } else {
            System.out.println("Index tidak valid.");
        }
    }

    // DELETE
    public void hapusTransaksi(int index) {
        if (index >= 0 && index < daftarTransaksi.size()) {
            daftarTransaksi.remove(index);
            System.out.println("Transaksi berhasil dihapus!");
        } else {
            System.out.println("Index tidak valid.");
        }
    }

    // READ
    public List<Transaksi> getSemuaTransaksi() {
        return daftarTransaksi;
    }
}
