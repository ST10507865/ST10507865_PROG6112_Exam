/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gardenservicegui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class GardenServiceGUI extends JFrame implements ActionListener {

    private JTextField txtName, txtPrice;
    private JRadioButton rbLeaf, rbLawn, rbHedge;
    private ButtonGroup serviceGroup;
    private JButton btnProcess;
    private JMenuItem menuExit, menuProcess, menuClear;

    public GardenServiceGUI() {
        setTitle("Garden Service");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuExit = new JMenuItem("Exit");
        menuFile.add(menuExit);

        JMenu menuTools = new JMenu("Tools");
        menuProcess = new JMenuItem("Process");
        menuClear = new JMenuItem("Clear");
        menuTools.add(menuProcess);
        menuTools.add(menuClear);

        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Customer Name
        mainPanel.add(new JLabel("Customer Name:"));
        txtName = new JTextField();
        mainPanel.add(txtName);

        // Garden Services (Radio Buttons)
        mainPanel.add(new JLabel("Garden Services:"));
        JPanel radioPanel = new JPanel(new GridLayout(3, 1));
        rbLeaf = new JRadioButton("Leaf Clearance");
        rbLawn = new JRadioButton("Lawn Mowing");
        rbHedge = new JRadioButton("Hedge Cutting");

        serviceGroup = new ButtonGroup();
        serviceGroup.add(rbLeaf);
        serviceGroup.add(rbLawn);
        serviceGroup.add(rbHedge);

        radioPanel.add(rbLeaf);
        radioPanel.add(rbLawn);
        radioPanel.add(rbHedge);
        mainPanel.add(radioPanel);

        // Price
        mainPanel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        mainPanel.add(txtPrice);

        // Process Button
        mainPanel.add(new JLabel(""));
        btnProcess = new JButton("PROCESS");
        mainPanel.add(btnProcess);

        add(mainPanel, BorderLayout.CENTER);

        // Event Listeners
        btnProcess.addActionListener(this);
        menuExit.addActionListener(this);
        menuProcess.addActionListener(this);
        menuClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnProcess || e.getSource() == menuProcess) {
            processData();
        } else if (e.getSource() == menuClear) {
            clearForm();
        } else if (e.getSource() == menuExit) {
            System.exit(0);
        }
    }

    private void processData() {
        try {
            String name = txtName.getText().trim();
            String priceText = txtPrice.getText().trim();

            if (name.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name and price.");
                return;
            }

            double price = Double.parseDouble(priceText);

            String service = "";
            if (rbLeaf.isSelected()) {
                service = "Leaf Clearance";
            } else if (rbLawn.isSelected()) {
                service = "Lawn Mowing";
            } else if (rbHedge.isSelected()) {
                service = "Hedge Cutting";
            } else {
                JOptionPane.showMessageDialog(this, "Please select a garden service.");
                return;
            }

            // Calculations
            double vat = price * 0.15;
            double discount = price * 0.05;
            double total = (price - discount) + vat;

            // Message dialog
            String message = "Customer Name: " + name + "\n"
                    + "GARDEN SERVICE: " + service + "\n"
                    + "VAT: R " + String.format("%.1f", vat) + "\n"
                    + "DISCOUNT: R " + String.format("%.1f", discount) + "\n"
                    + "TOTAL: R " + String.format("%.1f", total);

            JOptionPane.showMessageDialog(this, message, "Message", JOptionPane.INFORMATION_MESSAGE);

            // Save to file
            saveToFile(name, service, vat, discount, total);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for price.");
        }
    }

    private void saveToFile(String name, String service, double vat, double discount, double total) {
        try {
            FileWriter writer = new FileWriter("data.txt", true);
            writer.write("DATA LOG\n");
            writer.write("****************************************\n");
            writer.write("Customer Name: " + name + "\n");
            writer.write("GARDEN SERVICE: " + service + "\n");
            writer.write("VAT: R " + String.format("%.1f", vat) + "\n");
            writer.write("DISCOUNT: R " + String.format("%.1f", discount) + "\n");
            writer.write("TOTAL: R " + String.format("%.1f", total) + "\n");
            writer.write("****************************************\n\n");
            writer.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing to file.");
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtPrice.setText("");
        serviceGroup.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GardenServiceGUI();
            }
        });
    }
}