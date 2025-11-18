/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package controller;

import javax.swing.table.DefaultTableModel;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author chefu
 */
public class BarangControllerIT {
    
    public BarangControllerIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of Tabel method, of class BarangController.
     */
    @Test
    public void testTabel() {
        System.out.println("Tabel");
        BarangController instance = new BarangController();
        DefaultTableModel result = instance.Tabel();
        assertNotNull("Tabel tidak boleh null", result);
        assertEquals("Jumlah kolom harus 6", 6, result.getColumnCount());
    }

    /**
     * Test of tampilkanData method, of class BarangController.
     */
    @Test
    public void testTampilkanData() {
        System.out.println("tampilkanData");
        BarangController instance = new BarangController();
        instance.Tabel(); // inisialisasi kolom
        instance.tampilkanData();
        DefaultTableModel model = instance.Tabel();
        assertTrue("Tabel harus memiliki data", model.getRowCount() >= 3); // berdasarkan dummy
    }

    /**
     * Test of tambahData method, of class BarangController.
     */
    @Test
    public void testTambahData() {
        System.out.println("tambahData");
        int id = 999;
        String a = "Barang Test";
        String b = "Kategori Test";
        int c = 100;
        int d = 10;
        double e = 12345.0;
        BarangController instance = new BarangController();
        boolean result = instance.tambahData(id, a, b, c, d, e);
        assertTrue("Tambah data seharusnya berhasil", result);
    }

    /**
     * Test of ubahData method, of class BarangController.
     */
    @Test
    public void testUbahData() {
        System.out.println("ubahData");
        int z = 999;
        String a = "Barang Test Ubah";
        String b = "Kategori Ubah";
        int c = 200;
        double e = 54321.0;
        BarangController instance = new BarangController();
        boolean result = instance.ubahData(z, a, b, c, e);
        assertTrue("Ubah data seharusnya berhasil", result);
    }

    /**
     * Test of hapusData method, of class BarangController.
     */
    @Test
    public void testHapusData() {
        System.out.println("hapusData");
        int a = 999;
        BarangController instance = new BarangController();
        boolean result = instance.hapusData(a);
        assertTrue("Hapus data seharusnya berhasil", result);
    }

    /**
     * Test of urutUlang method, of class BarangController.
     */
    @Test
    public void testUrutUlang() {
        System.out.println("urutUlang");
        BarangController instance = new BarangController();
        instance.urutUlang();
        // Tidak ada assert karena hanya memastikan tidak error
    }
    
}
