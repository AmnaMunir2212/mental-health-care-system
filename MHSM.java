/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mhs.m;

/**
 *
 * @author user
 */
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.Timer;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;


abstract class User {
    protected String username;
    protected String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public abstract void viewDashboard();
}

class SplashScreen extends JFrame {
    public SplashScreen() {
        setTitle(" ");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image
                ImageIcon icon = new ImageIcon("C:/Users/user/Downloads/a.png"); // Change path if needed
                g.drawImage(icon.getImage(), 0, 0, getWidth(), getHeight(), this);

             }
        };

        add(panel);
        setVisible(true);

        // Timer: Show for 6 seconds, then move to login
          new Timer(5000, e -> {
          ((Timer)e.getSource()).stop(); // Stop timer
          dispose();
          new Main_Menu();
          }).start();
   }
}

class Main_Menu extends JFrame
{
   Main_Menu()
   {
          setTitle("Mental HealthCare System");
                  setSize(550, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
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
        // Button size and spacing
      int btnWidth = 200;
      int btnHeight = 50;
      int startX = 190;
      int startY = 30;
      int margin = 20;

        // Create buttons
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(startX, startY, btnWidth, btnHeight);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bgPanel.add(loginBtn);
        loginBtn.addActionListener(e -> {
    dispose();
    new LoginForm();
});

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(startX, startY + (btnHeight + margin), btnWidth, btnHeight);
        registerBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bgPanel.add(registerBtn);
        registerBtn.addActionListener(e -> {
    dispose();
    new RegisterForm();
});
        
        JButton adminBtn = new JButton("Admin Panel");
        adminBtn.setBounds(startX, startY + 2 * (btnHeight + margin), btnWidth, btnHeight);
        adminBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bgPanel.add(adminBtn);
        adminBtn.addActionListener(e -> {
    dispose();
    new AdminLoginForm();
});

        
        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(startX, startY + 3 * (btnHeight + margin), btnWidth, btnHeight);
        exitBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bgPanel.add(exitBtn);
        // Add action
      
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}
 // RegisterForm Class
class RegisterForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;

    public RegisterForm() {
        setTitle("Register");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image
                ImageIcon icon = new ImageIcon("C:/Users/user/Downloads/AM.png"); // Change path if needed
                g.drawImage(icon.getImage(), 0, 0, getWidth(), getHeight(), this);

             }
        };
     
        bgPanel.setLayout(null); 
        setContentPane(bgPanel); 
        
        JLabel titleLabel = new JLabel("Register New User");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(100, 20, 250, 30);
        bgPanel.add(titleLabel);

        JLabel roleLabel = new JLabel("Select Role:");
        roleLabel.setBounds(50, 70, 100, 25);
        bgPanel.add(roleLabel);

        String[] roles = {"Patient", "Doctor"};
        roleCombo = new JComboBox<>(roles);
        roleCombo.setBounds(160, 70, 150, 25);
        bgPanel.add(roleCombo);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 110, 100, 25);
        bgPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 110, 150, 25);
        bgPanel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 150, 100, 25);
        bgPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 150, 150, 25);
        bgPanel.add(passwordField);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(130, 200, 120, 30);
        bgPanel.add(registerBtn);

        // Action: Save user to file
        registerBtn.addActionListener(e -> registerUser());
      
        setVisible(true);
    }

    private void registerUser() {
        String role = (String) roleCombo.getSelectedItem();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all fields.");
        return;
    }
if (username.length() < 3 || username.length() > 20) {
    JOptionPane.showMessageDialog(this, "Username must be 3 to 20 characters long.");
    return;
}
if (password.length() < 6) {
    JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.");
    return;
}

    String filename = role.equals("Patient") ? "patients.txt" : "doctors.txt";
    String uniqueID = generateUniqueID(role);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(uniqueID + "," +username + "," + password);
            writer.newLine();
            JOptionPane.showMessageDialog(this, role + " registered successfully!\nID: " + uniqueID
    + "\nUsername: " + username);
          dispose();
            new Main_Menu(); // return to main menu
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving data.");
            e.printStackTrace();
        }
    }
    private String generateUniqueID(String role) {
    File file = new File(role.equals("Patient") ? "patients.txt" : "doctors.txt");
    int lastNumber = 1000; // starting number for both

    try (Scanner scanner = new Scanner(file)) {
        String lastLine = null;
        while (scanner.hasNextLine()) {
            lastLine = scanner.nextLine();
        }

        if (lastLine != null && !lastLine.isEmpty()) {
            String[] parts = lastLine.split(",");
            String id = parts[0]; 
            lastNumber = Integer.parseInt(id.replaceAll("[^0-9]", ""));
        }
    } catch (Exception e) {
        // Safe to ignore
    }

    return role.equals("Patient") ? "MR" + (lastNumber + 1) : "EMP" + (lastNumber + 1);
}

}


class LoginForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;

    public LoginForm() {
        setTitle("User Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
         JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image
                ImageIcon icon = new ImageIcon("C:/Users/user/Downloads/AM.png"); // Change path if needed
                g.drawImage(icon.getImage(), 0, 0, getWidth(), getHeight(), this);

             }
        };
         
        JLabel titleLabel = new JLabel("Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(150, 20, 100, 30);
        bgPanel.add(titleLabel);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(50, 70, 100, 25);
        bgPanel.add(roleLabel);

        roleCombo = new JComboBox<>(new String[]{"Patient", "Doctor"});
        roleCombo.setBounds(160, 70, 150, 25);
        bgPanel.add(roleCombo);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 110, 100, 25);
        bgPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 110, 150, 25);
        bgPanel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 150, 100, 25);
        bgPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 150, 150, 25);
        bgPanel.add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(130, 200, 120, 30);
        bgPanel.add(loginBtn);

        // Action: Login verification
        loginBtn.addActionListener(e -> {
            try {
                loginUser();
            } catch (IOException ex) {
                System.out.println("Login failed."+ex.getMessage());
            }
        });
        bgPanel.setLayout(null); 
        setContentPane(bgPanel); 
        setVisible(true);
    }

    private void loginUser() throws FileNotFoundException, IOException {
        String role = (String) roleCombo.getSelectedItem();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        String filename = role.equals("Patient") ? "patients.txt" : "doctors.txt";

        boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] creds = line.split(",");
   if (creds.length >= 3 && creds[1].equals(username) && creds[2].equals(password)){
    found = true;
                    break;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading data.");
            return;
        }

        if (found) {
            JOptionPane.showMessageDialog(this, "Login successful as " + role + "!");
            dispose();

       User user = null;
if (role.equals("Patient")) {
    user = new Patient(username, password);
} else if (role.equals("Doctor")) {
    user = new Doctor(username, password);
} 
if (user != null) {
    user.viewDashboard();
}

        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password!");
        }
    }
}
public class MHSM {
    public static void main(String[] args) {
    new SplashScreen();
}
}