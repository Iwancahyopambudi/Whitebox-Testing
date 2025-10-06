package com.praktikum.whitebox.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KategoriTest {

    // Constructor & Getter/Setter
    @Test
    void testConstructorAndGettersSetters() {
        Kategori k1 = new Kategori();
        k1.setKode("K001");
        k1.setNama("Elektronik");
        k1.setDeskripsi("Kategori barang elektronik");
        k1.setAktif(false);

        assertEquals("K001", k1.getKode());
        assertEquals("Elektronik", k1.getNama());
        assertEquals("Kategori barang elektronik", k1.getDeskripsi());
        assertFalse(k1.isAktif());

        // Constructor dengan parameter
        Kategori k2 = new Kategori("K002", "Fashion", "Kategori pakaian");
        assertEquals("K002", k2.getKode());
        assertEquals("Fashion", k2.getNama());
        assertEquals("Kategori pakaian", k2.getDeskripsi());
        assertTrue(k2.isAktif()); // default true
    }

    // equals-
    @Test
    void testEquals_SameObject() {
        Kategori k = new Kategori("K001", "A", "Desc");
        assertEquals(k, k);
    }

    @Test
    void testEquals_Null() {
        Kategori k = new Kategori("K001", "A", "Desc");
        assertNotEquals(k, null);
    }

    @Test
    void testEquals_DifferentClass() {
        Kategori k = new Kategori("K001", "A", "Desc");
        assertNotEquals(k, "string");
    }

    @Test
    void testEquals_SameKode() {
        Kategori k1 = new Kategori("K001", "A", "Desc");
        Kategori k2 = new Kategori("K001", "B", "Other");
        assertEquals(k1, k2);
        assertEquals(k1.hashCode(), k2.hashCode());
    }

    @Test
    void testEquals_DifferentKode() {
        Kategori k1 = new Kategori("K001", "A", "Desc");
        Kategori k2 = new Kategori("K002", "A", "Desc");
        assertNotEquals(k1, k2);
    }

    // hashCode konsistensi
    @Test
    void testHashCodeConsistency() {
        Kategori k1 = new Kategori("K001", "A", "Desc");
        assertEquals(k1.hashCode(), k1.hashCode());
    }

    // toString
    @Test
    void testToString_NotNull() {
        Kategori k = new Kategori("K001", "A", "Desc");
        String str = k.toString();
        assertNotNull(str);
        assertTrue(str.contains("Kategori{"));
        assertTrue(str.contains("kode='K001'"));
    }
}
