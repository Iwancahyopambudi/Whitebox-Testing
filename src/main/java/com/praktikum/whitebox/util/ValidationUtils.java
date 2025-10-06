package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;

public class ValidationUtils {

    // ============================================================
    // 🔹 Validasi kode produk (3–10 karakter alfanumerik)
    // ============================================================
    public static boolean isValidKodeProduk(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            return false;
        }
        String kodeBersih = kode.trim();
        return kodeBersih.matches("^[A-Za-z0-9]{3,10}$");
    }

    // ============================================================
    // 🔹 Validasi nama (3–100 karakter)
    // ============================================================
    public static boolean isValidNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            return false;
        }
        String namaBersih = nama.trim();
        return namaBersih.length() >= 3 && namaBersih.length() <= 100;
    }

    // ============================================================
    // 🔹 Validasi harga (harus positif)
    // ============================================================
    public static boolean isValidHarga(double harga) {
        return harga > 0;
    }

    // ============================================================
    // 🔹 Validasi stok & stok minimum (non-negatif)
    // ============================================================
    public static boolean isValidStok(int stok) {
        return stok >= 0;
    }

    public static boolean isValidStokMinimum(int stokMinimum) {
        return stokMinimum >= 0;
    }

    // ============================================================
    // 🔹 Validasi produk lengkap (versi eksplisit — full branch coverage)
    // ============================================================
    public static boolean isValidProduk(Produk produk) {
        if (produk == null) {
            return false;
        }

        boolean valid = true;

        // setiap kondisi diperiksa secara eksplisit
        if (!isValidKodeProduk(produk.getKode())) {
            valid = false;
        }
        if (!isValidNama(produk.getNama())) {
            valid = false;
        }
        if (!isValidNama(produk.getKategori())) {
            valid = false;
        }
        if (!isValidHarga(produk.getHarga())) {
            valid = false;
        }
        if (!isValidStok(produk.getStok())) {
            valid = false;
        }
        if (!isValidStokMinimum(produk.getStokMinimum())) {
            valid = false;
        }
        if (produk.getStok() < 0) {
            valid = false;
        }
        if (produk.getStokMinimum() < 0) {
            valid = false;
        }

        return valid;
    }

    // ============================================================
    // 🔹 Validasi kategori (kode, nama, dan panjang deskripsi ≤500)
    // ============================================================
    public static boolean isValidKategori(Kategori kategori) {
        if (kategori == null) {
            return false;
        }

        boolean valid = true;

        if (!isValidKodeProduk(kategori.getKode())) {
            valid = false;
        }
        if (!isValidNama(kategori.getNama())) {
            valid = false;
        }
        if (kategori.getDeskripsi() != null && kategori.getDeskripsi().length() > 500) {
            valid = false;
        }

        return valid;
    }

    // ============================================================
    // 🔹 Validasi persentase (0–100)
    // ============================================================
    public static boolean isValidPersentase(double persentase) {
        return persentase >= 0 && persentase <= 100;
    }

    // ============================================================
    // 🔹 Validasi kuantitas (positif)
    // ============================================================
    public static boolean isValidKuantitas(int kuantitas) {
        return kuantitas > 0;
    }
}
