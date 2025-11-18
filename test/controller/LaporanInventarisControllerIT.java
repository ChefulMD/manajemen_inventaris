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
public class LaporanInventarisControllerIT {
    
    public LaporanInventarisControllerIT() {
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
     * Test of buatTabel method, of class LaporanInventarisController.
     */
    @Test
    public void testBuatTabel() {
        System.out.println("buatTabel");
        LaporanInventarisController instance = new LaporanInventarisController();
        DefaultTableModel result = instance.buatTabel();
        assertNotNull("Tabel tidak boleh null", result);
        assertEquals("Jumlah kolom harus 4", 4, result.getColumnCount());
    }

    /**
     * Test of tampilkanData method, of class LaporanInventarisController.
     */
    @Test
    public void testTampilkanData() {
        System.out.println("tampilkanData");
        LaporanInventarisController instance = new LaporanInventarisController();
        instance.tampilkanData();
    }
    
}
