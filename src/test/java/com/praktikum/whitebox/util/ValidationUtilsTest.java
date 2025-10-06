package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilsTest {
    //Test isValidKodeProduk
    @Test
    @DisplayName("isValidKodeProduk: semua kondisi")
    void testIsValidKodeProduk() {
        assertFalse(ValidationUtils.isValidKodeProduk(null));          // null
        assertFalse(ValidationUtils.isValidKodeProduk(" "));           // kosong
        assertFalse(ValidationUtils.isValidKodeProduk("A"));           // < 3 karakter
        assertFalse(ValidationUtils.isValidKodeProduk("ABCDEFGHIJK")); // > 10 karakter
        assertFalse(ValidationUtils.isValidKodeProduk("AB@#"));        // karakter tidak valid
        assertTrue(ValidationUtils.isValidKodeProduk("ABC123"));       // valid normal
        assertTrue(ValidationUtils.isValidKodeProduk("  ABC123  "));   // dengan spasi
    }
    //Test isValidNama
    @Test
    @DisplayName("isValidNama: semua kondisi")
    void testIsValidNama() {
        assertFalse(ValidationUtils.isValidNama(null));
        assertFalse(ValidationUtils.isValidNama(" "));
        assertFalse(ValidationUtils.isValidNama("AB"));
        assertFalse(ValidationUtils.isValidNama("a".repeat(101)));
        assertTrue(ValidationUtils.isValidNama("Nama Produk"));
    }

    // Test isValidHarga
    @Test
    @DisplayName("isValidHarga: semua kondisi")
    void testIsValidHarga() {
        assertFalse(ValidationUtils.isValidHarga(0));
        assertFalse(ValidationUtils.isValidHarga(-5));
        assertTrue(ValidationUtils.isValidHarga(100));
    }

    // Test isValidStok & StokMinimum
    @Test
    @DisplayName("isValidStok & isValidStokMinimum: semua kondisi")
    void testIsValidStokDanStokMinimum() {
        assertTrue(ValidationUtils.isValidStok(0));
        assertTrue(ValidationUtils.isValidStok(10));
        assertFalse(ValidationUtils.isValidStok(-1));

        assertTrue(ValidationUtils.isValidStokMinimum(0));
        assertTrue(ValidationUtils.isValidStokMinimum(5));
        assertFalse(ValidationUtils.isValidStokMinimum(-2));
    }
    // Test isValidPersentase
    @Test
    @DisplayName("isValidPersentase: semua kondisi")
    void testIsValidPersentase() {
        assertFalse(ValidationUtils.isValidPersentase(-1));
        assertTrue(ValidationUtils.isValidPersentase(0));
        assertTrue(ValidationUtils.isValidPersentase(50));
        assertTrue(ValidationUtils.isValidPersentase(100));
        assertFalse(ValidationUtils.isValidPersentase(101));
    }
    // Test isValidKuantitas
    @Test
    @DisplayName("isValidKuantitas: semua kondisi")
    void testIsValidKuantitas() {
        assertFalse(ValidationUtils.isValidKuantitas(0));
        assertFalse(ValidationUtils.isValidKuantitas(-5));
        assertTrue(ValidationUtils.isValidKuantitas(10));
    }
    // Test isValidProduk (100% branch)
    @Test
    @DisplayName("isValidProduk: semua jalur logika termasuk stok & stokMinimum")
    void testIsValidProduk() {
        //Produk null
        assertFalse(ValidationUtils.isValidProduk(null));

        //Invalid kode produk
        Produk invalidKode = new Produk(" ", "Laptop", "Elektronik", 1000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidKode));

        //Invalid nama
        Produk invalidNama = new Produk("P001", "AB", "Elektronik", 1000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidNama));

        //Invalid kategori
        Produk invalidKategori = new Produk("P001", "Laptop", "  ", 1000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidKategori));

        //Invalid harga
        Produk invalidHarga = new Produk("P001", "Laptop", "Elektronik", 0, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidHarga));

        //Invalid stok (stok negatif tapi field lain valid — untuk memaksa eksekusi produk.getStok() >= 0)
        Produk invalidStok = new Produk("P001", "Laptop", "Elektronik", 1000, -1, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidStok));

        //Invalid stokMinimum (stokMinimum negatif tapi field lain valid — memaksa eksekusi produk.getStokMinimum() >= 0)
        Produk invalidStokMin = new Produk("P001", "Laptop", "Elektronik", 1000, 5, -1);
        assertFalse(ValidationUtils.isValidProduk(invalidStokMin));

        //Valid semua field
        Produk valid = new Produk("P002", "Laptop", "Elektronik", 1000, 10, 1);
        assertTrue(ValidationUtils.isValidProduk(valid));

        //Edge case: stok dan stokMinimum = 0 (semua valid → menutup semua branch terakhir)
        Produk zeroStock = new Produk("P003", "Monitor", "Elektronik", 500, 0, 0);
        assertTrue(ValidationUtils.isValidProduk(zeroStock));
    }
    //Test isValidKategori (100% branch)
    @Test
    @DisplayName("isValidKategori: semua kondisi dan cabang")
    void testIsValidKategori() {
        //Null kategori
        assertFalse(ValidationUtils.isValidKategori(null));

        //Invalid kode & nama
        Kategori invalid = new Kategori("@@@", "AB", "desc");
        assertFalse(ValidationUtils.isValidKategori(invalid));

        //Deskripsi null (should pass)
        Kategori deskripsiNull = new Kategori("K01", "Elektronik", null);
        assertTrue(ValidationUtils.isValidKategori(deskripsiNull));

        //Deskripsi valid (≤500)
        Kategori deskripsi500 = new Kategori("K02", "Makanan", "a".repeat(500));
        assertTrue(ValidationUtils.isValidKategori(deskripsi500));

        //Deskripsi >500 (should fail)
        Kategori deskripsi501 = new Kategori("K03", "Mainan", "a".repeat(501));
        assertFalse(ValidationUtils.isValidKategori(deskripsi501));

        //Kode/nama valid tapi deskripsi kosong string (masih valid)
        Kategori deskripsiKosong = new Kategori("K04", "Minuman", "");
        assertTrue(ValidationUtils.isValidKategori(deskripsiKosong));

        //Nama invalid tapi deskripsi null (untuk menutup branch terakhir)
        Kategori namaInvalid = new Kategori("K05", "AB", null);
        assertFalse(ValidationUtils.isValidKategori(namaInvalid));
    }
}
