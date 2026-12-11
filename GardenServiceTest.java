/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.main;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author PC
 */
public class GardenServiceTest {
    
    public GardenServiceTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of GetTotalCustomers method, of class GardenService.
     */
    @Test
    public void testGetTotalCustomers() {
        System.out.println("GetTotalCustomers");
        GardenService instance = new GardenService();
        int expResult = 0;
        int result = instance.GetTotalCustomers();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of GetAverageCustomers method, of class GardenService.
     */
    @Test
    public void testGetAverageCustomers() {
        System.out.println("GetAverageCustomers");
        GardenService instance = new GardenService();
        double expResult = 0.0;
        double result = instance.GetAverageCustomers();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of GetMostCustomersByMonth method, of class GardenService.
     */
    @Test
    public void testGetMostCustomersByMonth() {
        System.out.println("GetMostCustomersByMonth");
        GardenService instance = new GardenService();
        String expResult = "";
        String result = instance.GetMostCustomersByMonth();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
