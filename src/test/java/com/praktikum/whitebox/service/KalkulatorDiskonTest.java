package com.praktikum.whitebox.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorDiskonTest {

    private final KalkulatorDiskon kalkulator = new KalkulatorDiskon();

    // --- Validasi input ---
    @Test
    void testHitungDiskon_HargaNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> kalkulator.hitungDiskon(-1000, 5, "PREMIUM"));
    }

    @Test
    void testHitungDiskon_KuantitasNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> kalkulator.hitungDiskon(1000, -1, "REGULER"));
    }

    // --- Diskon Kuantitas ---
    @Test
    void testDiskonKuantitasKurangDari5() {
        double d = kalkulator.hitungDiskon(1000, 1, "LAINNYA");
        assertEquals(0, d);
    }

    @Test
    void testDiskonKuantitas5() {
        double d = kalkulator.hitungDiskon(1000, 5, "LAINNYA");
        assertEquals(1000 * 5 * 0.05, d);
    }

    @Test
    void testDiskonKuantitas10() {
        double d = kalkulator.hitungDiskon(1000, 10, "LAINNYA");
        assertEquals(1000 * 10 * 0.10, d);
    }

    @Test
    void testDiskonKuantitas50() {
        double d = kalkulator.hitungDiskon(1000, 50, "LAINNYA");
        assertEquals(1000 * 50 * 0.15, d);
    }

    @Test
    void testDiskonKuantitas100() {
        double d = kalkulator.hitungDiskon(1000, 100, "LAINNYA");
        assertEquals(1000 * 100 * 0.20, d);
    }

    // --- Diskon Tipe Pelanggan ---
    @Test
    void testDiskonPelangganPremium() {
        double d = kalkulator.hitungDiskon(1000, 1, "PREMIUM");
        assertEquals(1000 * 1 * 0.10, d);
    }

    @Test
    void testDiskonPelangganReguler() {
        double d = kalkulator.hitungDiskon(1000, 1, "REGULER");
        assertEquals(1000 * 1 * 0.05, d);
    }

    @Test
    void testDiskonPelangganBaru() {
        double d = kalkulator.hitungDiskon(1000, 1, "BARU");
        assertEquals(1000 * 1 * 0.02, d);
    }

    @Test
    void testDiskonPelangganLainnya() {
        double d = kalkulator.hitungDiskon(1000, 1, "LAINNYA");
        assertEquals(0, d);
    }

    // --- Maksimal diskon (cap 30%) ---
    @Test
    void testDiskonCap30Persen() {
        // Kuantitas >= 100 (20%) + Premium (10%) = 30%
        double d = kalkulator.hitungDiskon(1000, 200, "PREMIUM");
        assertEquals(1000 * 200 * 0.30, d);
    }

    // --- hitungHargaSetelahDiskon ---
    @Test
    void testHitungHargaSetelahDiskon() {
        double harga = 1000;
        int qty = 10;
        double diskon = kalkulator.hitungDiskon(harga, qty, "REGULER");
        double hargaSetelah = kalkulator.hitungHargaSetelahDiskon(harga, qty, "REGULER");
        assertEquals(harga * qty - diskon, hargaSetelah);
    }

    // --- getKategoriDiskon ---
    @Test
    void testKategoriDiskonTanpa() {
        assertEquals("TANPA_DISKON", kalkulator.getKategoriDiskon(0));
    }

    @Test
    void testKategoriDiskonRingan() {
        assertEquals("DISKON_RINGAN", kalkulator.getKategoriDiskon(0.05));
    }

    @Test
    void testKategoriDiskonSedang() {
        assertEquals("DISKON_SEDANG", kalkulator.getKategoriDiskon(0.15));
    }

    @Test
    void testKategoriDiskonBesar() {
        assertEquals("DISKON_BESAR", kalkulator.getKategoriDiskon(0.25));
    }
}
