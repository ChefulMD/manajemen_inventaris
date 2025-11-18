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
public class ManageBarangViewIT {
    
    public ManageBarangViewIT() {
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
     * Test of tampil method, of class ManageBarangView.
     */
    @Test
    public void testTampil() {
        System.out.println("tampil");
        ManageBarangView instance = new ManageBarangView();
        instance.tampil();
        
    }

    /**
     * Test of main method, of class ManageBarangView.
     */
    @Test
    public void testMain() {
        System.out.println("ManageBarangView");
        String[] args = null;
        ManageBarangView.main(args);
        
    }
    
}
