/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package view;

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
public class HapusBarangIT {
    
    public HapusBarangIT() {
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
     * Test of setIsi method, of class HapusBarang.
     */
    @Test
    public void testSetIsi() {
        System.out.println("setIsi");
        String Uid = "";
        String Uname = "";
        HapusBarang instance = new HapusBarang();
        instance.setIsi(Uid, Uname);
        
    }

    /**
     * Test of main method, of class HapusBarang.
     */
    @Test
    public void testMain() {
        System.out.println("HapusBarangView");
        String[] args = null;
        HapusBarang.main(args);
    }
    
}
