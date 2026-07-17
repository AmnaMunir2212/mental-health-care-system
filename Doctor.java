/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mhs.m;

import java.awt.Font;
import java.awt.Graphics;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.*;

/**
 *
 * @author user
 */
class Doctor extends User {
    public Doctor(String username, String password) {
        super(username, password);
    }

    @Override
    public void viewDashboard() {
        new DoctorDashboard(username);
    }
}
class DoctorDashboard extends JFrame {
    private String doctorUsername;

    public DoctorDashboard(String doctorUsername) {
        this.doctorUsername = doctorUsername;
        setTitle("Doctor Dashboard");
        setSize(550, 300);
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
            setContentPane(bgPanel);
            setVisible(true);
    
        
           // Button size and spacing
int btnWidth = 230;
int btnHeight = 50;
int startX = 190;
int startY = 30;
int margin = 20;
        JButton prescribe = new JButton("Write Prescription");
        prescribe.setBounds(startX, startY, btnWidth, btnHeight);
        prescribe.setFont(new Font("Segoe UI", Font.BOLD, 19));

        
        JButton viewPrescriptions = new JButton("View Prescriptions");
viewPrescriptions.setBounds(startX, startY + (btnHeight + margin), btnWidth, btnHeight);
viewPrescriptions.setFont(new Font("Segoe UI", Font.BOLD, 19));
bgPanel.add(viewPrescriptions);

viewPrescriptions.addActionListener(e -> showPastPrescriptions());

        JButton logout = new JButton("Logout");
        logout.setBounds(startX, startY + 2*(btnHeight + margin), btnWidth, btnHeight);
        logout.setFont(new Font("Segoe UI", Font.BOLD, 19));

        
        bgPanel.add(prescribe);
        bgPanel.add(logout);

        prescribe.addActionListener(e -> writePrescription());
        logout.addActionListener(e -> {
            dispose();
            JOptionPane.showMessageDialog(null, "Logged Out!");
            new Main_Menu();
        });

                
    }
    private void showPastPrescriptions() {
    String mrNo = JOptionPane.showInputDialog(this, "Enter Patient MR No:");

    if (mrNo == null || mrNo.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "MR No cannot be empty.");
        return;
    }

    StringBuilder result = new StringBuilder();
    try (Scanner scanner = new Scanner(new File("prescriptions.txt"))) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.startsWith(mrNo + "|")) {
                result.append(line).append("\n");
            }
        }

        if (result.length() == 0) {
            JOptionPane.showMessageDialog(this, "No prescriptions found for MR No: " + mrNo);
        } else {
            JTextArea textArea = new JTextArea(result.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Past Prescriptions", JOptionPane.INFORMATION_MESSAGE);
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading prescriptions file.");
    }
}


    private void writePrescription() {
    String[] diseases = {"Anxiety", "Depression", "Bipolar Disorder", "Schizophrenia", "OCD", "PTSD"};
    String[] meds = {"Fluoxetine","Sertraline","Olanzapine","Lithium","Clonazepam","Escitalopram","Risperidone","Quetiapine","Diazepam", "Aripiprazole"};

    JTextField patientUsername = new JTextField();
    JTextField patientName = new JTextField();
    JComboBox<String> diseaseList = new JComboBox<>(diseases);
    JComboBox<String> medicineList = new JComboBox<>(meds);
    JTextField dosageField = new JTextField();
    JTextField frequencyField = new JTextField();

    Object[] inputs = {
        "Patient Username:", patientUsername,
        "Patient Name:", patientName,
        "Disease:", diseaseList,
        "Medicine:", medicineList,
        "Dosage (5-100mg):", dosageField,
        "Frequency:", frequencyField
    };

    int option = JOptionPane.showConfirmDialog(this, inputs, "New Prescription", JOptionPane.OK_CANCEL_OPTION);
    if (option == JOptionPane.OK_OPTION) {
        try {
            // ✅ Check empty fields
            if (patientUsername.getText().trim().isEmpty() || 
                patientName.getText().trim().isEmpty() || 
                dosageField.getText().trim().isEmpty() || 
                frequencyField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.");
                return;
            }

            // ✅ Check if patient is registered
            if (!isPatientRegistered(patientUsername.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Patient username not registered!");
                return;
            }

            String mrNo = getMRNo(patientUsername.getText().trim());
                if (mrNo == null) {
                    JOptionPane.showMessageDialog(this, "Patient not found!");
                    return;
                }

            // ✅ Check valid dosage
            int dosage = Integer.parseInt(dosageField.getText().trim());
            if (dosage < 5 || dosage > 100) throw new NumberFormatException();

String line = String.join("|",
                    mrNo,
                    patientUsername.getText().trim(),
                    patientName.getText().trim(),
                    (String) diseaseList.getSelectedItem(),
                    (String) medicineList.getSelectedItem(),
                    dosageField.getText().trim(),
                    frequencyField.getText().trim());
            
            try (FileWriter writer = new FileWriter("prescriptions.txt", true)) {
                writer.write(line + "\n");
                JOptionPane.showMessageDialog(this, "Prescription saved!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Dosage must be a number between 5 and 100.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "File write error.");
        }
    }
}
    private String getMRNo(String username) {
        try (Scanner sc = new Scanner(new File("patients.txt"))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                if (parts.length >= 2 && parts[1].equals(username)) {
                    return parts[0]; // Return MR No
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Patients file not found");
        }
        return null;
    }

    private boolean isPatientRegistered(String username) {
        return getMRNo(username) != null;
    }
}
    


