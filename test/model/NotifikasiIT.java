/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package model;

import java.sql.Timestamp;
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
public class NotifikasiIT {
    
    private Notifikasi instance;
    
    public NotifikasiIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        Timestamp waktu = Timestamp.valueOf("2025-11-17 15:30:00");
        instance = new Notifikasi(301, 1, "Stok rendah untuk Barang A", "belum_dibaca", waktu);
    }
    
    @After
    public void tearDown() {
        instance = null;
    }

    /**
     * Test of getIdNotifikasi method, of class Notifikasi.
     */
    @Test
    public void testGetIdNotifikasi() {
        System.out.println("getIdNotifikasi");
        int expResult = 301;
        int result = instance.getIdNotifikasi();
        assertEquals(expResult, result);
    }

    /**
     * Test of setIdNotifikasi method, of class Notifikasi.
     */
    @Test
    public void testSetIdNotifikasi() {
        System.out.println("setIdNotifikasi");
        instance.setIdNotifikasi(302);
        assertEquals(302, instance.getIdNotifikasi());
    }

    /**
     * Test of getIdBarang method, of class Notifikasi.
     */
    @Test
    public void testGetIdBarang() {
        System.out.println("getIdBarang");
        int expResult = 1;
        int result = instance.getIdBarang();
        assertEquals(expResult, result);
    }

    /**
     * Test of setIdBarang method, of class Notifikasi.
     */
    @Test
    public void testSetIdBarang() {
        System.out.println("setIdBarang");
        instance.setIdBarang(2);
        assertEquals(2, instance.getIdBarang());
    }

    /**
     * Test of getPesan method, of class Notifikasi.
     */
    @Test
    public void testGetPesan() {
        System.out.println("getPesan");
        String expResult = "Stok rendah untuk Barang A";
        String result = instance.getPesan();
        assertEquals(expResult, result);
    }

    /**
     * Test of setPesan method, of class Notifikasi.
     */
    @Test
    public void testSetPesan() {
        System.out.println("setPesan");
        instance.setPesan("Barang B hampir habis");
        assertEquals("Barang B hampir habis", instance.getPesan());
    }

    /**
     * Test of getStatus method, of class Notifikasi.
     */
    @Test
    public void testGetStatus() {
        System.out.println("getStatus");
        String expResult = "belum_dibaca";
        String result = instance.getStatus();
        assertEquals(expResult, result);
    }

    /**
     * Test of setStatus method, of class Notifikasi.
     */
    @Test
    public void testSetStatus() {
        System.out.println("setStatus");
        instance.setStatus("dibaca");
        assertEquals("dibaca", instance.getStatus());
    }

    /**
     * Test of getTanggalNotifikasi method, of class Notifikasi.
     */
    @Test
    public void testGetTanggalNotifikasi() {
        System.out.println("getTanggalNotifikasi");
        Timestamp expResult = Timestamp.valueOf("2025-11-17 15:30:00");
        Timestamp result = instance.getTanggalNotifikasi();
        assertEquals(expResult, result);
    }

    /**
     * Test of setTanggalNotifikasi method, of class Notifikasi.
     */
    @Test
    public void testSetTanggalNotifikasi() {
        System.out.println("setTanggalNotifikasi");
        Timestamp newTime = Timestamp.valueOf("2025-12-01 10:00:00");
        instance.setTanggalNotifikasi(newTime);
        assertEquals(newTime, instance.getTanggalNotifikasi());
    }
    
}
