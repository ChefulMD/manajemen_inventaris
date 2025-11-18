

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4Suite.java to edit this template
 */

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.Test;


/**
 *
 * @author chefu
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({model.ModelITSuite.class, view.ViewITSuite.class, main.MainITSuite.class, image.ImageITSuite.class, controller.ControllerITSuite.class, config.ConfigITSuite.class})
public class RootSuite {

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() throws Exception {
    }

    @After
    public void tearDown() throws Exception {
    }
    
    @Test
    public void dummyTest() {
        // Tidak melakukan apa-apa
    }

    
}
