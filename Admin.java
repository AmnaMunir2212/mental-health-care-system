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
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.*;

/**
 *
 * @author user
 */
class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void viewDashboard() {
        new AdminDashboard();
    }
}

class AdminLoginForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public AdminLoginForm() {
        setTitle("Admin Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // 👇 Custom JPanel with background image
        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(new ImageIcon("C:/Users/user/Downloads/A2.png").getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        bgPanel.setLayout(null);
        setContentPane(bgPanel); // Add the panel to frame

        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(130, 20, 200, 30);
        bgPanel.add(titleLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 70, 100, 25);
        bgPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 70, 150, 25);
        bgPanel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 110, 100, 25);
        bgPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 110, 150, 25);
        bgPanel.add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(130, 160, 120, 30);
        bgPanel.add(loginBtn);

        loginBtn.addActionListener(e -> loginAdmin());

        setVisible(true);
    }

    private void loginAdmin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.equals("admin") && password.equals("admin123")) {
            JOptionPane.showMessageDialog(this, "Welcome Admin!");
            dispose();
            new Admin(username, password).viewDashboard();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid admin credentials!");
        }
    }
}
class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        
        JPanel bgPanel = new JPanel() {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(new ImageIcon("C:/Users/user/Downloads/A1.png").getImage(), 0, 0, getWidth(), getHeight(), this);
    }
};
        
        bgPanel.setLayout(null); 
        setContentPane(bgPanel);
// Button size and spacing
int btnWidth = 200;
int btnHeight = 50;
int startX = 190;
int startY = 30;
int margin = 20;

JButton viewPatients = new JButton("View All Patients");
viewPatients.setBounds(startX, startY, btnWidth, btnHeight);
viewPatients.setFont(new Font("Segoe UI", Font.BOLD, 19));

JButton viewDoctors = new JButton("View All Doctors");
viewDoctors.setBounds(startX, startY + (btnHeight + margin), btnWidth, btnHeight);
viewDoctors.setFont(new Font("Segoe UI", Font.BOLD, 19));

JButton deleteUser = new JButton("Delete User");
deleteUser.setBounds(startX, startY + 2 * (btnHeight + margin), btnWidth, btnHeight);
deleteUser.setFont(new Font("Segoe UI", Font.BOLD, 19));

JButton logout = new JButton("Logout");
logout.setBounds(startX, startY + 3 * (btnHeight + margin), btnWidth, btnHeight);
logout.setFont(new Font("Segoe UI", Font.BOLD, 19));
 
        bgPanel.add(viewPatients);
        bgPanel.add(viewDoctors);
        bgPanel.add(deleteUser);
        bgPanel.add(logout);

        viewPatients.addActionListener(e -> showFileContents("patients.txt"));
        viewDoctors.addActionListener(e -> showFileContents("doctors.txt"));
        deleteUser.addActionListener(e -> deleteUser());
        logout.addActionListener(e -> {
            dispose();
            JOptionPane.showMessageDialog(null, "Admin Logged Out!");
            new Main_Menu();
        });

        setVisible(true);
    }

    private void showFileContents(String filename) {
        try (Scanner sc = new Scanner(new File(filename))) {
            StringBuilder content = new StringBuilder();
            while (sc.hasNextLine()) {
                content.append(sc.nextLine()).append("\n");
            }
            JOptionPane.showMessageDialog(this, content.toString());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading " + filename);
        }
    }

   private void deleteUser() {
   String idToDelete = JOptionPane.showInputDialog(this, "Enter MR No / Emp No to delete:");
    if (idToDelete == null) return;
    if (idToDelete.isEmpty()) return;

    boolean deletedFromPatients = deleteFromFile("patients.txt", idToDelete);
    boolean deletedFromDoctors = deleteFromFile("doctors.txt", idToDelete);

    if (deletedFromPatients || deletedFromDoctors) {
        JOptionPane.showMessageDialog(this, "User '" + idToDelete + "' deleted successfully.");
    } else {
        JOptionPane.showMessageDialog(this, "User '" + idToDelete + "' not found.");
    }
}
private boolean deleteFromFile(String filename, String idToDelete) {
    File file = new File(filename);
    File tempFile = new File("temp_" + filename);
    boolean deleted = false;

    try (Scanner sc = new Scanner(file);
         FileWriter fw = new FileWriter(tempFile)) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split(",");
if (parts.length >= 1 && parts[0].trim().equalsIgnoreCase(idToDelete.trim()))
{
                deleted = true;
                // skip writing this line (deletes the user)
            } else {
                fw.write(line + "\n");
            }
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error deleting from " + filename);
    }

    if (!file.delete()) {
        JOptionPane.showMessageDialog(this, "Failed to delete original file: " + filename);
    }
    if (!tempFile.renameTo(file)) {
        JOptionPane.showMessageDialog(this, "Failed to rename temp file for: " + filename);
    }

    return deleted;
}
}