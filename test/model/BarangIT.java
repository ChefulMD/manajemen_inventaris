/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package model;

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
public class BarangIT {
    
    public BarangIT() {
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
     * Test of setIdBarang and getIdBarang method, of class Barang.
     */
    @Test
    public void testSetAndGetIdBarang() {
        System.out.println("setIdBarang & getIdBarang");
        Barang instance = new Barang();
        int expected = 1;
        instance.setIdBarang(expected);
        assertEquals(expected, instance.getIdBarang());
    }

    /**
     * Test of setNamaBarang and getNamaBarang method, of class Barang.
     */
    @Test
    public void testSetAndGetNamaBarang() {
        System.out.println("setNamaBarang & getNamaBarang");
        Barang instance = new Barang();
        String expected = "Barang A";
        instance.setNamaBarang(expected);
        assertEquals(expected, instance.getNamaBarang());
    }

    /**
     * Test of setKategoriBarang and getKategoriBarang method, of class Barang.
     */
    @Test
    public void testSetAndGetKategoriBarang() {
        System.out.println("setKategoriBarang & getKategoriBarang");
        Barang instance = new Barang();
        String expected = "Kategori 1";
        instance.setKategoriBarang(expected);
        assertEquals(expected, instance.getKategoriBarang());
    }

    /**
     * Test of setStok and getStok method, of class Barang.
     */
    @Test
    public void testSetAndGetStok() {
        System.out.println("setStok & getStok");
        Barang instance = new Barang();
        int expected = 50;
        instance.setStok(expected);
        assertEquals(expected, instance.getStok());
    }

    /**
     * Test of setStokMinimum and getStokMinimum method, of class Barang.
     */
    @Test
    public void testSetAndGetStokMinimum() {
        System.out.println("setStokMinimum & getStokMinimum");
        Barang instance = new Barang();
        int expected = 10;
        instance.setStokMinimum(expected);
        assertEquals(expected, instance.getStokMinimum());
    }

    /**
     * Test of setHargaSatuan and getHargaSatuan method, of class Barang.
     */
    @Test
    public void testSetAndGetHargaSatuan() {
        System.out.println("setHargaSatuan & getHargaSatuan");
        Barang instance = new Barang();
        double expected = 5000.00;
        instance.setHargaSatuan(expected);
        assertEquals(expected, instance.getHargaSatuan(), 0.001);
    }
    
}
