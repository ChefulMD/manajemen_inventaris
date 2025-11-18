/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.SQLException;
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
public class NotifikasiControllerIT {
    
    public NotifikasiControllerIT() {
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
     * Test of getNotifikasi method, of class NotifikasiController.
     */
    @Test
    public void testGetNotifikasi() {
        System.out.println("getNotifikasi");
        NotifikasiController instance = new NotifikasiController();
        ResultSet result = instance.getNotifikasi();
        boolean expected = true;
        boolean actual = false;
        try {
            actual = (result != null && result.next());
        } catch (SQLException e) {
            fail("Gagal membaca hasil notifikasi: " + e.getMessage());
        }
        assertEquals("Notifikasi harus tersedia", expected, actual);
    }

    /**
     * Test of getBarangInfo method, of class NotifikasiController.
     */
    @Test
    public void testGetBarangInfo() {
        System.out.println("getBarangInfo");
        int idBarang = 1; // sesuaikan dengan data yang ada di tb_barang
        NotifikasiController instance = new NotifikasiController();
        String result = instance.getBarangInfo(idBarang);
        boolean expected = true;
        boolean actual = (result != null && result.startsWith("Barang:"));
        assertEquals("Informasi barang harus tersedia", expected, actual);
    }

    /**
     * Test of tandaiDibaca method, of class NotifikasiController.
     */
    @Test
    public void testTandaiDibaca() {
        System.out.println("tandaiDibaca");
        int idNotifikasi = 0; // sesuaikan dengan data yang ada di tb_notifikasi
        NotifikasiController instance = new NotifikasiController();
        try {
            instance.tandaiDibaca(idNotifikasi);
            boolean expected = true;
            boolean actual = true; // jika tidak exception, dianggap sukses
            assertEquals("Notifikasi harus berhasil ditandai sebagai dibaca", expected, actual);
        } catch (Exception e) {
            fail("Gagal menandai notifikasi: " + e.getMessage());
        }
    }
    
}
