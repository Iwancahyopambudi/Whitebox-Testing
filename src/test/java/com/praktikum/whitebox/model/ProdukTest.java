package com.praktikum.whitebox.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdukTest {

    private Produk produk;

    @BeforeEach
    void setUp() {
        produk = new Produk("P001", "Produk A", "Kategori1", 10000.0, 10, 5);
    }

    // Constructor & Getter/Setter
    @Test
    void testConstructorAndGettersSetters() {
        Produk p = new Produk();
        p.setKode("X01");
        p.setNama("Produk X");
        p.setKategori("KategoriX");
        p.setHarga(5000);
        p.setStok(3);
        p.setStokMinimum(2);
        p.setAktif(false);

        assertEquals("X01", p.getKode());
        assertEquals("Produk X", p.getNama());
        assertEquals("KategoriX", p.getKategori());
        assertEquals(5000, p.getHarga());
        assertEquals(3, p.getStok());
        assertEquals(2, p.getStokMinimum());
        assertFalse(p.isAktif());
    }

    // isStokHabis
    @Test
    void testIsStokHabis_True() {
        produk.setStok(0);
        assertTrue(produk.isStokHabis());
    }

    @Test
    void testIsStokHabis_False() {
        produk.setStok(5);
        assertFalse(produk.isStokHabis());
    }

    // --- isStokMenipis ---
    @Test
    void testIsStokMenipis_True() {
        produk.setStok(3);
        produk.setStokMinimum(5);
        assertTrue(produk.isStokMenipis());
    }

    @Test
    void testIsStokMenipis_False_StokHabis() {
        produk.setStok(0);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokMenipis());
    }

    @Test
    void testIsStokMenipis_False_StokAman() {
        produk.setStok(10);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokMenipis());
    }

    // --- isStokAman ---
    @Test
    void testIsStokAman_True() {
        produk.setStok(10);
        produk.setStokMinimum(5);
        assertTrue(produk.isStokAman());
    }

    @Test
    void testIsStokAman_False() {
        produk.setStok(5);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
    }

    // kurangiStok
    @Test
    void testKurangiStok_Valid() {
        produk.kurangiStok(5);
        assertEquals(5, produk.getStok());
    }

    @Test
    void testKurangiStok_JumlahNegatif() {
        assertThrows(IllegalArgumentException.class, () -> produk.kurangiStok(-1));
    }

    @Test
    void testKurangiStok_JumlahLebihBesarDariStok() {
        assertThrows(IllegalArgumentException.class, () -> produk.kurangiStok(20));
    }

    // tambahStok
    @Test
    void testTambahStok_Valid() {
        produk.tambahStok(5);
        assertEquals(15, produk.getStok());
    }

    @Test
    void testTambahStok_JumlahNegatif() {
        assertThrows(IllegalArgumentException.class, () -> produk.tambahStok(0));
    }

    // hitungTotalHarga
    @Test
    void testHitungTotalHarga_Valid() {
        double total = produk.hitungTotalHarga(2);
        assertEquals(20000.0, total);
    }

    @Test
    void testHitungTotalHarga_JumlahNegatif() {
        assertThrows(IllegalArgumentException.class, () -> produk.hitungTotalHarga(0));
    }

    // equals & hashCode
    @Test
    void testEquals_SameObject() {
        assertEquals(produk, produk);
    }

    @Test
    void testEquals_Null() {
        assertNotEquals(produk, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(produk, "string");
    }

    @Test
    void testEquals_SameKode() {
        Produk produk2 = new Produk("P001", "Produk B", "KategoriX", 20000, 1, 1);
        assertEquals(produk, produk2);
        assertEquals(produk.hashCode(), produk2.hashCode());
    }

    @Test
    void testEquals_DifferentKode() {
        Produk produk2 = new Produk("P002", "Produk A", "Kategori1", 10000, 10, 5);
        assertNotEquals(produk, produk2);
    }

    // toString
    @Test
    void testToString_NotNull() {
        String str = produk.toString();
        assertTrue(str.contains("Produk{"));
        assertTrue(str.contains("kode='P001'"));
    }
}
