/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package controller;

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
public class AdminControllerIT {
    
    public AdminControllerIT() {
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
     * Test of cekLogin method, of class AdminController.
     */
    @Test
    public void testCekLogin() {
        System.out.println("cekLoginValid");
        String a = "Madi";
        String b = "12345";
        AdminController instance = new AdminController();
        boolean expResult = true;
        boolean result = instance.cekLogin(a, b);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }
    
    @Test
    public void testCekLoginInvalid() {
        System.out.println("cekLogin invalid");
        String a = "salah";
        String b = "salah";
        AdminController instance = new AdminController();
        boolean expResult = false;
        boolean result = instance.cekLogin(a, b);
        assertEquals(expResult, result);
    }

    /**
     * Test of cekLogin method with empty credentials.
     */
    @Test
    public void testCekLoginKosong() {
        System.out.println("cekLogin kosong");
        String a = "";
        String b = "";
        AdminController instance = new AdminController();
        boolean expResult = false;
        boolean result = instance.cekLogin(a, b);
        assertEquals(expResult, result);
    }
    
}
