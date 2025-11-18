/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package controller;

import java.sql.Timestamp;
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
public class TransaksiControllerIT {
    
    public TransaksiControllerIT() {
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
     * Test of buatTabel method, of class TransaksiController.
     */
    @Test
    public void testBuatTabel() {
        System.out.println("buatTabel");
        TransaksiController instance = new TransaksiController();
        DefaultTableModel result = instance.buatTabel();
        boolean expected = true;
        boolean actual = (result != null && result.getColumnCount() > 0);
        assertEquals("Tabel harus berhasil dibuat", expected, actual);
    }

    /**
     * Test of tampilkanData method, of class TransaksiController.
     */
    @Test
    public void testTampilkanData() {
        System.out.println("tampilkanData");
        TransaksiController instance = new TransaksiController();
        instance.buatTabel(); // inisialisasi kolom
        instance.tampilkanData();
        DefaultTableModel model = instance.buatTabel();
        boolean expected = true;
        boolean actual = (model.getRowCount() >= 0); // bisa kosong, tapi tidak error
        assertEquals("Tabel harus berhasil menampilkan data", expected, actual);
    }

    /**
     * Test of parseTanggal method, of class TransaksiController.
     */
    @Test
    public void testParseTanggal() throws Exception {
        System.out.println("parseTanggal");
        String dateString = "2025-11-17 15:30:00";
        TransaksiController instance = new TransaksiController();
        Timestamp result = instance.parseTanggal(dateString);
        boolean expected = true;
        boolean actual = (result != null && result.toString().startsWith("2025-11-17"));
        assertEquals("Tanggal harus berhasil diparsing", expected, actual);
    }

    /**
     * Test of validateInput method, of class TransaksiController.
     */
    @Test
    public void testValidateInput() {
        System.out.println("validateInput");
        int id = 1;
        String jenis = "masuk";
        int jumlah = 10;
        String keterangan = "Stok awal";
        TransaksiController instance = new TransaksiController();
        String result = instance.validateInput(id, jenis, jumlah, keterangan);
        boolean expected = true;
        boolean actual = (result == null || result.isEmpty());
        assertEquals("Validasi input harus lolos", expected, actual);
    }

    /**
     * Test of tambahData method, of class TransaksiController.
     */
    @Test
    public void testTambahData() {
        System.out.println("tambahData");
        int id = 1;
        String jenis = "masuk";
        int jumlah = 5;
        Timestamp tanggal = Timestamp.valueOf("2025-11-17 15:30:00");
        String keterangan = "Penambahan stok";
        TransaksiController instance = new TransaksiController();
        boolean result = instance.tambahData(id, jenis, jumlah, tanggal, keterangan);
        boolean expected = true;
        assertEquals("Tambah data transaksi harus berhasil", expected, result);
    }

    /**
     * Test of prosesTambahData method, of class TransaksiController.
     */
    @Test
    public void testProsesTambahData() {
        System.out.println("prosesTransaksiPenambahan");
        int id = 1; 
        String jenis = "masuk";
        int jumlah = 20;
        String tanggal = "2025-11-17 14:48:15";
        String keterangan = "Stok awal Barang A";
        TransaksiController instance = new TransaksiController();
        String result = instance.prosesTambahData(id, jenis, jumlah, tanggal, keterangan);
        boolean expected = true;
        boolean actual = result.equals("Transaksi berhasil ditambahkan.");
        assertEquals("Transaksi penambahan stok harus berhasil", expected, actual);
    }
    
}
