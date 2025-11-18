/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package config;

import java.sql.Connection;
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
public class DatabaseConnectionIT {
    
    public DatabaseConnectionIT() {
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
     * Test of getConnection method, of class DatabaseConnection.
     */
    @Test
    public void testGetConnection() {
        System.out.println("getConnection");
        Connection result = DatabaseConnection.getConnection();
        assertNotNull("Koneksi GaGal : Null", result);
    }

    /**
     * Test of closeConnection method, of class DatabaseConnection.
     */
    @Test
    public void testCloseConnection() {
        System.out.println("closeConnection");
        DatabaseConnection.closeConnection();
    }
    
}
