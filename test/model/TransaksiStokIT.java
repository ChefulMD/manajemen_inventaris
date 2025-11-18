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
public class TransaksiStokIT {
    
    private TransaksiStok instance;
     
    public TransaksiStokIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
         instance = new TransaksiStok();
    }
    
    @After
    public void tearDown() {
        instance = null;
    }

    /**
     * Test of getIdTransaksi method, of class TransaksiStok.
     */
    @Test
    public void testGetIdTransaksi() {
        System.out.println("getIdTransaksi");
        instance.setIdTransaksi(1001);
        int expResult = 1001;
        int result = instance.getIdTransaksi();
        assertEquals(expResult, result);
    }

    /**
     * Test of setIdTransaksi method, of class TransaksiStok.
     */
    @Test
    public void testSetIdTransaksi() {
        System.out.println("setIdTransaksi");
        instance.setIdTransaksi(1002);
        assertEquals(1002, instance.getIdTransaksi());
    }

    /**
     * Test of getIdBarang method, of class TransaksiStok.
     */
    @Test
    public void testGetIdBarang() {
        System.out.println("getIdBarang");
        instance.setIdBarang(1);
        int expResult = 1;
        int result = instance.getIdBarang();
        assertEquals(expResult, result);
    }

    /**
     * Test of setIdBarang method, of class TransaksiStok.
     */
    @Test
    public void testSetIdBarang() {
        System.out.println("setIdBarang");
        instance.setIdBarang(2);
        assertEquals(2, instance.getIdBarang());
    }
    /**
     * Test of getJenisTransaksi method, of class TransaksiStok.
     */
    @Test
    public void testGetJenisTransaksi() {
        System.out.println("getJenisTransaksi");
        instance.setJenisTransaksi("masuk");
        String expResult = "masuk";
        String result = instance.getJenisTransaksi();
        assertEquals(expResult, result);
    }

    /**
     * Test of setJenisTransaksi method, of class TransaksiStok.
     */
    @Test
    public void testSetJenisTransaksi() {
        System.out.println("setJenisTransaksi");
        instance.setJenisTransaksi("keluar");
        assertEquals("keluar", instance.getJenisTransaksi());
    }

    /**
     * Test of getJumlah method, of class TransaksiStok.
     */
    @Test
    public void testGetJumlah() {
        System.out.println("getJumlah");
        instance.setJumlah(20);
        int expResult = 20;
        int result = instance.getJumlah();
        assertEquals(expResult, result);
    }

    /**
     * Test of setJumlah method, of class TransaksiStok.
     */
    @Test
    public void testSetJumlah() {
        System.out.println("setJumlah");
        instance.setJumlah(35);
        assertEquals(35, instance.getJumlah());
    }

    /**
     * Test of getTanggalTransaksi method, of class TransaksiStok.
     */
    @Test
    public void testGetTanggalTransaksi() {
        System.out.println("getTanggalTransaksi");
        Timestamp waktu = Timestamp.valueOf("2025-11-17 15:30:00");
        instance.setTanggalTransaksi(waktu);
        Timestamp result = instance.getTanggalTransaksi();
        assertEquals(waktu, result);
    }

    /**
     * Test of setTanggalTransaksi method, of class TransaksiStok.
     */
    @Test
    public void testSetTanggalTransaksi() {
        System.out.println("setTanggalTransaksi");
        Timestamp waktu = Timestamp.valueOf("2025-12-01 10:00:00");
        instance.setTanggalTransaksi(waktu);
        assertEquals(waktu, instance.getTanggalTransaksi());
    }

    /**
     * Test of getKeterangan method, of class TransaksiStok.
     */
    @Test
    public void testGetKeterangan() {
        System.out.println("getKeterangan");
        instance.setKeterangan("Stok awal Barang A");
        String expResult = "Stok awal Barang A";
        String result = instance.getKeterangan();
        assertEquals(expResult, result);
    }

    /**
     * Test of setKeterangan method, of class TransaksiStok.
     */
    @Test
    public void testSetKeterangan() {
        System.out.println("setKeterangan");
        instance.setKeterangan("Barang B terjual");
        assertEquals("Barang B terjual", instance.getKeterangan());
    }
    
}
