/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

public class GardenService implements IGardenService {

    // Single-dimensional array
    private int[] customers = {90, 15, 50, 25, 55, 91};

    // Two-dimensional array
    private String[][] data = {
        {"JANUARY", "90"},
        {"FEBRUARY", "15"},
        {"MARCH", "50"},
        {"APRIL", "25"},
        {"MAY", "55"},
        {"JUNE", "91"}
    };

    @Override
    public int GetTotalCustomers() {
        int total = 0;
        for (int i = 0; i < customers.length; i++) {
            total = total + customers[i];
        }
        return total;
    }

    @Override
    public double GetAverageCustomers() {
        int total = GetTotalCustomers();
        double average = (double) total / customers.length;
        return average;
    }

    @Override
    public String GetMostCustomersByMonth() {
        int max = customers[0];
        int index = 0;

        for (int i = 1; i < customers.length; i++) {
            if (customers[i] > max) {
                max = customers[i];
                index = i;
            }
        }
        return data[index][0];
    }

}