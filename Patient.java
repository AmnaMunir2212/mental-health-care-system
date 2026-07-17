/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mhs.m;

import java.awt.Font;
import java.awt.Graphics;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.*;

/**
 *
 * @author user
 */
class Patient extends User {
    public Patient(String username, String password) {
        super(username, password);
    }

    @Override
    public void viewDashboard() {
        new PatientDashboard(username);
    }
}

class PatientDashboard extends JFrame {
    private String username;

    public PatientDashboard(String username) {
        this.username = username;
        setTitle("Patient Dashboard");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        JPanel bgPanel = new JPanel() {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(new ImageIcon("C:/Users/user/Downloads/A1.png").getImage(), 0, 0, getWidth(), getHeight(), this);
    }
};
        bgPanel.setLayout(null);

     // Button size and spacing
int btnWidth = 230;
int btnHeight = 50;
int startX = 190;
int startY = 30;
int margin = 20;

        JButton viewPrescription = new JButton("View Prescription");
        viewPrescription.setBounds(startX, startY, btnWidth, btnHeight);
        viewPrescription.setFont(new Font("Segoe UI", Font.BOLD, 19));

        
        JButton bookAppointment = new JButton("Book Appointment");
        bookAppointment.setBounds(startX, startY + (btnHeight + margin), btnWidth, btnHeight);
        bookAppointment.setFont(new Font("Segoe UI", Font.BOLD, 19));

        
        JButton viewAppointments = new JButton("View Appointments");
        viewAppointments.setBounds(startX, startY + 2 * (btnHeight + margin), btnWidth, btnHeight);
        viewAppointments.setFont(new Font("Segoe UI", Font.BOLD, 19));

        JButton viewBill = new JButton("View Bill");
        viewBill.setBounds(startX, startY + 3 * (btnHeight + margin), btnWidth, btnHeight);
        viewBill.setFont(new Font("Segoe UI", Font.BOLD, 18));
        
        JButton logout = new JButton("Logout");
        logout.setBounds(startX, startY + 4 * (btnHeight + margin), btnWidth, btnHeight);
        logout.setFont(new Font("Segoe UI", Font.BOLD, 19));

        bgPanel.add(viewPrescription);
        bgPanel.add(bookAppointment);
        bgPanel.add(viewAppointments);
        bgPanel.add(logout);
        bgPanel.add(viewBill);


        viewPrescription.addActionListener(e -> viewPrescription());
        bookAppointment.addActionListener(e -> {
            try {
                bookAppointment();
            } catch (IOException ex) {
                System.out.println("Login failed."+ex.getMessage());
            }
        });
        viewAppointments.addActionListener(e -> viewAppointments());
        viewBill.addActionListener(e -> viewBill());
        logout.addActionListener(e -> {
            dispose();
            JOptionPane.showMessageDialog(null, "Logged Out!");
            new Main_Menu();
        });
        setContentPane(bgPanel);
  
        setVisible(true);
    }

    private void viewPrescription() {
        try (Scanner scanner = new Scanner(new File("prescriptions.txt"))) {
            StringBuilder result = new StringBuilder();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.startsWith(username)) {
                    result.append(line).append("\n");
                }
            }
            JOptionPane.showMessageDialog(this, result.length() > 0 ? result.toString() : "No prescription found.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading prescriptions.");
        }
    }

private void bookAppointment() throws IOException {
    JComboBox<String> doctorDropdown = new JComboBox<>();
    JTextField dateField = new JTextField();
    JTextField timeField = new JTextField();
    JTextField amountField = new JTextField();
    amountField.setEditable(false);

    // Hardcoded doctor name + fee mapping
    Map<String, String> doctorFeeMap = new LinkedHashMap<>();
    doctorFeeMap.put("Dr. Ahsan Khan", "1500");
    doctorFeeMap.put("Dr. Sana Malik", "2000");
    doctorFeeMap.put("Dr. Ahmed Raza", "1800");
    doctorFeeMap.put("Dr. Hina Farooq", "1600");
    doctorFeeMap.put("Dr. Bilal Shaikh", "1900");

    // Fill dropdown
    for (String docName : doctorFeeMap.keySet()) {
        doctorDropdown.addItem(docName);
    }

    // Auto-fill fee on doctor selection
    doctorDropdown.addActionListener(e -> {
        String selectedDoctor = (String) doctorDropdown.getSelectedItem();
        amountField.setText(doctorFeeMap.get(selectedDoctor));
    });

    // Trigger autofill on load
    if (doctorDropdown.getItemCount() > 0) {
        doctorDropdown.setSelectedIndex(0);
    }
    Object[] fields = {
        "Select Doctor:", doctorDropdown,
        "Date (YYYY-MM-DD):", dateField,
        "Time (e.g. 10:00 AM):", timeField,
        "Consultation Fee (PKR):", amountField
    };

    int option = JOptionPane.showConfirmDialog(this, fields, "Book Appointment", JOptionPane.OK_CANCEL_OPTION);
    if (option == JOptionPane.OK_OPTION) {
        String doctor = (String) doctorDropdown.getSelectedItem();
        String date = dateField.getText();
        String time = timeField.getText();
        String amount = amountField.getText();

        try (FileWriter fw = new FileWriter("appointments.txt", true)) {
            fw.write(username + "," + doctor + "," + date + "," + time + "\n");
        }

        try (FileWriter fw = new FileWriter("bills.txt", true)) {
            fw.write(username + "," + doctor + "," + date + "," + time + "," + amount + ",Unpaid\n");
            JOptionPane.showMessageDialog(this, "Appointment Booked & Bill Generated!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error generating bill.");
        }
    if (date.isEmpty() || time.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please fill all fields.");
    return;
}
    }  
}
    private void viewAppointments() {
        try (Scanner scanner = new Scanner(new File("appointments.txt"))) {
            StringBuilder result = new StringBuilder();
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts[0].equals(username)) {
                    result.append("Doctor: ").append(parts[1])
                          .append(" | Date: ").append(parts[2])
                          .append(" | Time: ").append(parts[3]).append("\n");
                }
            }
            JOptionPane.showMessageDialog(this, result.length() > 0 ? result.toString() : "No appointments found.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading appointments.");
        }
    }
    private void viewBill() {
    try (Scanner scanner = new Scanner(new File("bills.txt"))) {
        StringBuilder result = new StringBuilder();
        int count = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[0].equals(username)) {
                count++;
                result.append("Bill #").append(count).append("\n")
                      .append("Doctor: ").append(parts[1]).append("\n")
                      .append("Date: ").append(parts[2]).append("\n")
                      .append("Time: ").append(parts[3]).append("\n")
                      .append("Amount: ").append(parts[4]).append(" PKR\n")
                      .append("Status: ").append(parts[5]).append("\n")
                      .append("----------------------\n");
            }
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(this, "No bills found.");
        } else {
            String[] options = {"Close", "Mark Bill as Paid"};
            int choice = JOptionPane.showOptionDialog(this, result.toString(), "Your Bills",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                    null, options, options[0]);

            if (choice == 1) {
                markBillAsPaid();
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error reading bills.");
    }
}
private void markBillAsPaid() {
    try {
        File inputFile = new File("bills.txt");
        File tempFile = new File("temp_bills.txt");

        try (Scanner scanner = new Scanner(inputFile);
             FileWriter writer = new FileWriter(tempFile)) {

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length >= 6 && parts[0].equals(username) && parts[5].equalsIgnoreCase("Unpaid")) {
                    // mark as paid
                    writer.write(String.join(",", parts[0], parts[1], parts[2], parts[3], parts[4], "Paid") + "\n");
                } else {
                    writer.write(line + "\n");
                }
            }
        }

        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            JOptionPane.showMessageDialog(this, "All unpaid bills marked as Paid!");
        } else {
            JOptionPane.showMessageDialog(this, "Error updating bill status.");
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error processing bill payment.");
    }
}
}
