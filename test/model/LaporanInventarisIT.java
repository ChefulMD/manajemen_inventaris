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
public class LaporanInventarisIT {
    
    private LaporanInventaris instance;
    
    public LaporanInventarisIT() {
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
        instance = new LaporanInventaris(101, 1, 50, waktu);
    }
    
    @After
    public void tearDown() {
        instance = null;
    }

    /**
     * Test of getIdLaporan method, of class LaporanInventaris.
     */
    @Test
    public void testGetIdLaporan() {
        System.out.println("getIdLaporan");
        int expResult = 101;
        int result = instance.getIdLaporan();
        assertEquals(expResult, result);
    }

    /**
     * Test of setIdLaporan method, of class LaporanInventaris.
     */
    @Test
    public void testSetIdLaporan() {
        System.out.println("setIdLaporan");
        instance.setIdLaporan(202);
        assertEquals(202, instance.getIdLaporan());
    }

    /**
     * Test of getIdBarang method, of class LaporanInventaris.
     */
    @Test
    public void testGetIdBarang() {
        System.out.println("getIdBarang");
        int expResult = 1;
        int result = instance.getIdBarang();
        assertEquals(expResult, result);
    }

    /**
     * Test of setIdBarang method, of class LaporanInventaris.
     */
    @Test
    public void testSetIdBarang() {
        System.out.println("setIdBarang");
        instance.setIdBarang(2);
        assertEquals(2, instance.getIdBarang());
    }

    /**
     * Test of getStokSaatIni method, of class LaporanInventaris.
     */
    @Test
    public void testGetStokSaatIni() {
        System.out.println("getStokSaatIni");
        int expResult = 50;
        int result = instance.getStokSaatIni();
        assertEquals(expResult, result);
    }

    /**
     * Test of setStokSaatIni method, of class LaporanInventaris.
     */
    @Test
    public void testSetStokSaatIni() {
        System.out.println("setStokSaatIni");
        instance.setStokSaatIni(75);
        assertEquals(75, instance.getStokSaatIni());
    }

    /**
     * Test of getTanggalLaporan method, of class LaporanInventaris.
     */
    @Test
    public void testGetTanggalLaporan() {
        System.out.println("getTanggalLaporan");
        Timestamp expResult = Timestamp.valueOf("2025-11-17 15:30:00");
        Timestamp result = instance.getTanggalLaporan();
        assertEquals(expResult, result);
    }

    /**
     * Test of setTanggalLaporan method, of class LaporanInventaris.
     */
    @Test
    public void testSetTanggalLaporan() {
        System.out.println("setTanggalLaporan");
        Timestamp newTime = Timestamp.valueOf("2025-12-01 10:00:00");
        instance.setTanggalLaporan(newTime);
        assertEquals(newTime, instance.getTanggalLaporan());
    }
    
}
