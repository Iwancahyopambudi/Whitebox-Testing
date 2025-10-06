package com.praktikum.whitebox;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class MainTest {

    @Test
    void testMainOutput() {
        // Simpan stream asli
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // Jalankan main()
        Main.main(new String[]{});

        // Kembalikan output ke normal
        System.setOut(originalOut);

        // Ambil hasil output
        String output = outputStream.toString();

        // Validasi isi output
        assertTrue(output.contains("Hello and welcome!"));
        for (int i = 1; i <= 5; i++) {
            assertTrue(output.contains("i = " + i));
        }

        // Pastikan total baris output sesuai harapan
        String[] lines = output.strip().split("\\r?\\n");
        assertEquals(6, lines.length);
    }
}
