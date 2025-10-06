package com.praktikum.whitebox.service;

import com.praktikum.whitebox.model.Produk;
import com.praktikum.whitebox.repository.RepositoryProduk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ServiceInventarisTest {

    private RepositoryProduk repository;
    private ServiceInventaris service;

    @BeforeEach
    void setup() {
        repository = mock(RepositoryProduk.class);
        service = new ServiceInventaris(repository);
    }

    // tambahProduk
    @Test
    void testTambahProduk_InvalidProduk() {
        Produk invalid = new Produk(); // tidak valid
        assertFalse(service.tambahProduk(invalid));
    }

    @Test
    void testTambahProduk_SudahAda() {
        Produk p = new Produk("K001", "Nama", "Kategori", 1000, 1, 0);
        when(repository.cariByKode("K001")).thenReturn(Optional.of(p));
        assertFalse(service.tambahProduk(p));
    }

    @Test
    void testTambahProduk_Sukses() {
        Produk p = new Produk("K002", "Nama", "Kategori", 1000, 1, 0);
        when(repository.cariByKode("K002")).thenReturn(Optional.empty());
        when(repository.simpan(p)).thenReturn(true);
        assertTrue(service.tambahProduk(p));
    }

    @Test
    void testTambahProduk_GagalSimpan() {
        Produk p = new Produk("K003", "Nama", "Kategori", 1000, 1, 0);
        when(repository.cariByKode("K003")).thenReturn(Optional.empty());
        when(repository.simpan(p)).thenReturn(false);
        assertFalse(service.tambahProduk(p));
    }

    // hapusProduk
    @Test
    void testHapusProduk_KodeTidakValid() {
        assertFalse(service.hapusProduk("??"));
    }

    @Test
    void testHapusProduk_TidakAda() {
        when(repository.cariByKode("K004")).thenReturn(Optional.empty());
        assertFalse(service.hapusProduk("K004"));
    }

    @Test
    void testHapusProduk_StokMasihAda() {
        Produk p = new Produk("K005", "Nama", "Kategori", 1000, 5, 0);
        when(repository.cariByKode("K005")).thenReturn(Optional.of(p));
        assertFalse(service.hapusProduk("K005"));
    }

    @Test
    void testHapusProduk_Berhasil() {
        Produk p = new Produk("K006", "Nama", "Kategori", 1000, 0, 0);
        when(repository.cariByKode("K006")).thenReturn(Optional.of(p));
        when(repository.hapus("K006")).thenReturn(true);
        assertTrue(service.hapusProduk("K006"));
    }

    @Test
    void testHapusProduk_Gagal() {
        Produk p = new Produk("K007", "Nama", "Kategori", 1000, 0, 0);
        when(repository.cariByKode("K007")).thenReturn(Optional.of(p));
        when(repository.hapus("K007")).thenReturn(false);
        assertFalse(service.hapusProduk("K007"));
    }

    //  cariProdukByKode
    @Test
    void testCariProdukByKode_Invalid() {
        assertEquals(Optional.empty(), service.cariProdukByKode("??"));
    }

    @Test
    void testCariProdukByKode_Valid() {
        Produk p = new Produk("K008", "Nama", "Kategori", 1000, 1, 0);
        when(repository.cariByKode("K008")).thenReturn(Optional.of(p));
        assertEquals(Optional.of(p), service.cariProdukByKode("K008"));
    }

    //  updateStok
    @Test
    void testUpdateStok_InvalidKode() {
        assertFalse(service.updateStok("??", 10));
    }

    @Test
    void testUpdateStok_StokNegatif() {
        assertFalse(service.updateStok("K009", -1));
    }

    @Test
    void testUpdateStok_ProdukTidakAda() {
        when(repository.cariByKode("K010")).thenReturn(Optional.empty());
        assertFalse(service.updateStok("K010", 5));
    }

    @Test
    void testUpdateStok_Berhasil() {
        Produk p = new Produk("K011", "Nama", "Kategori", 1000, 1, 0);
        when(repository.cariByKode("K011")).thenReturn(Optional.of(p));
        when(repository.updateStok("K011", 20)).thenReturn(true);
        assertTrue(service.updateStok("K011", 20));
    }

    @Test
    void testUpdateStok_Gagal() {
        Produk p = new Produk("K012", "Nama", "Kategori", 1000, 1, 0);
        when(repository.cariByKode("K012")).thenReturn(Optional.of(p));
        when(repository.updateStok("K012", 20)).thenReturn(false);
        assertFalse(service.updateStok("K012", 20));
    }

    //  keluarStok
    @Test
    void testKeluarStok_KodeInvalid() {
        assertFalse(service.keluarStok("??", 5));
    }

    @Test
    void testKeluarStok_JumlahNegatif() {
        assertFalse(service.keluarStok("K013", 0));
    }

    @Test
    void testKeluarStok_ProdukTidakAda() {
        when(repository.cariByKode("K014")).thenReturn(Optional.empty());
        assertFalse(service.keluarStok("K014", 5));
    }

    @Test
    void testKeluarStok_ProdukTidakAktif() {
        Produk p = new Produk("K015", "Nama", "Kategori", 1000, 10, 0);
        p.setAktif(false);
        when(repository.cariByKode("K015")).thenReturn(Optional.of(p));
        assertFalse(service.keluarStok("K015", 5));
    }

    @Test
    void testKeluarStok_StokTidakCukup() {
        Produk p = new Produk("K016", "Nama", "Kategori", 1000, 2, 0);
        when(repository.cariByKode("K016")).thenReturn(Optional.of(p));
        assertFalse(service.keluarStok("K016", 5));
    }

    @Test
    void testKeluarStok_Berhasil() {
        Produk p = new Produk("K017", "Nama", "Kategori", 1000, 10, 0);
        when(repository.cariByKode("K017")).thenReturn(Optional.of(p));
        when(repository.updateStok("K017", 5)).thenReturn(true);
        assertTrue(service.keluarStok("K017", 5));
    }

    @Test
    void testKeluarStok_Gagal() {
        Produk p = new Produk("K018", "Nama", "Kategori", 1000, 10, 0);
        when(repository.cariByKode("K018")).thenReturn(Optional.of(p));
        when(repository.updateStok("K018", 5)).thenReturn(false);
        assertFalse(service.keluarStok("K018", 5));
    }

    // masukStok
    @Test
    void testMasukStok_KodeInvalid() {
        assertFalse(service.masukStok("??", 5));
    }

    @Test
    void testMasukStok_JumlahNegatif() {
        assertFalse(service.masukStok("K019", 0));
    }

    @Test
    void testMasukStok_ProdukTidakAda() {
        when(repository.cariByKode("K020")).thenReturn(Optional.empty());
        assertFalse(service.masukStok("K020", 5));
    }

    @Test
    void testMasukStok_ProdukTidakAktif() {
        Produk p = new Produk("K021", "Nama", "Kategori", 1000, 10, 0);
        p.setAktif(false);
        when(repository.cariByKode("K021")).thenReturn(Optional.of(p));
        assertFalse(service.masukStok("K021", 5));
    }

    @Test
    void testMasukStok_Berhasil() {
        Produk p = new Produk("K022", "Nama", "Kategori", 1000, 10, 0);
        when(repository.cariByKode("K022")).thenReturn(Optional.of(p));
        when(repository.updateStok("K022", 15)).thenReturn(true);
        assertTrue(service.masukStok("K022", 5));
    }

    @Test
    void testMasukStok_Gagal() {
        Produk p = new Produk("K023", "Nama", "Kategori", 1000, 10, 0);
        when(repository.cariByKode("K023")).thenReturn(Optional.of(p));
        when(repository.updateStok("K023", 15)).thenReturn(false);
        assertFalse(service.masukStok("K023", 5));
    }

    //  getProdukStokMenipis & getProdukStokHabis
    @Test
    void testGetProdukStokMenipis() {
        List<Produk> list = Collections.singletonList(new Produk("A", "x", "y", 1000, 1, 5));
        when(repository.cariProdukStokMenipis()).thenReturn(list);
        assertEquals(list, service.getProdukStokMenipis());
    }

    @Test
    void testGetProdukStokHabis() {
        List<Produk> list = Collections.singletonList(new Produk("B", "x", "y", 1000, 0, 5));
        when(repository.cariProdukStokHabis()).thenReturn(list);
        assertEquals(list, service.getProdukStokHabis());
    }

    // ====== hitungTotalNilaiInventaris & hitungTotalStok ======
    @Test
    void testHitungTotalNilaiInventarisKosong() {
        when(repository.cariSemua()).thenReturn(Collections.emptyList());
        assertEquals(0, service.hitungTotalNilaiInventaris());
    }

    @Test
    void testHitungTotalNilaiInventarisCampuran() {
        Produk aktif = new Produk("X", "A", "B", 1000, 2, 0);
        Produk nonAktif = new Produk("Y", "A", "B", 2000, 3, 0);
        nonAktif.setAktif(false);
        when(repository.cariSemua()).thenReturn(Arrays.asList(aktif, nonAktif));
        assertEquals(2000, service.hitungTotalNilaiInventaris()); // hanya produk aktif dihitung
    }

    @Test
    void testHitungTotalStokCampuran() {
        Produk aktif = new Produk("X", "A", "B", 1000, 2, 0);
        Produk nonAktif = new Produk("Y", "A", "B", 2000, 3, 0);
        nonAktif.setAktif(false);
        when(repository.cariSemua()).thenReturn(Arrays.asList(aktif, nonAktif));
        assertEquals(2, service.hitungTotalStok());
    }
}
