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
public class NotifikasiViewIT {
    
    public NotifikasiViewIT() {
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
     * Test of tampilkanNotifikasi method, of class NotifikasiView.
     */
    @Test
    public void testTampilkanNotifikasi() {
        System.out.println("TampilkanNotifikasiView");
        NotifikasiView instance = new NotifikasiView();
        instance.tampilkanNotifikasi();
       
    }

    /**
     * Test of main method, of class NotifikasiView.
     */
    @Test
    public void testMain() {
        System.out.println("TestMainView");
        String[] args = null;
        NotifikasiView.main(args);
       
    }
    
}
