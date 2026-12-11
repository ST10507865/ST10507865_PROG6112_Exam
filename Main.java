/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

public class Main {
    public static void main(String[] args) {
        GardenService service = new GardenService();
        PrintGardenService printer = new PrintGardenService(service);
        printer.printFullReport();
    }
}
