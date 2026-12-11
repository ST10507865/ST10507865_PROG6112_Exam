/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

public class PrintGardenService {

    private GardenService service;

    public PrintGardenService(GardenService service) {
        this.service = service;
    }

    public void printTotalCustomers() {
        System.out.println("TOTAL CUSTOMERS: " + service.GetTotalCustomers());
    }

    public void printAverageCustomers() {
        System.out.println("AVERAGE CUSTOMERS: " + (int) service.GetAverageCustomers());
    }

    public void printMostCustomersByMonth() {
        System.out.println("MOST CUSTOMERS BY MONTH: " + service.GetMostCustomersByMonth());
    }

    public void printFullReport() {
        System.out.println("GARDEN SERVICE REPORT - 2026");
        System.out.println("********************************");
        printTotalCustomers();
        printAverageCustomers();
        printMostCustomersByMonth();
        System.out.println("********************************");
    }

   
}