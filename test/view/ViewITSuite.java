/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4Suite.java to edit this template
 */
package view;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 *
 * @author chefu
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({view.TambahBarangViewIT.class, view.NotifikasiViewIT.class, view.AnggotaKelompokViewIT.class, view.EditBarangIT.class, view.MainViewIT.class, view.ManageBarangViewIT.class, view.HapusBarangIT.class, view.LaporanInventarisViewIT.class, view.AdminViewIT.class, view.TransaksiStokViewIT.class})
public class ViewITSuite {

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
    
}
