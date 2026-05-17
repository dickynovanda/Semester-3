package org.example.codelab01;

import javax.swing.*;
import java.awt.*;

public class HelloApplication {

    public static void main(String[] args) {
        //Frame Utama
        JFrame frame = new JFrame("Password Validation");
        frame.setSize(300, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        //Membuat komponen GUI
        JLabel label = new JLabel("Enter PIN (6 digits only):");
        JPasswordField passwordField = new JPasswordField(10);
        JButton button = new JButton("Validate");

        button.addActionListener(e -> {
            String password = new String(passwordField.getPassword());

            if (password.length() != 6) {
                JOptionPane.showMessageDialog(frame,
                        "PIN must be exactly 6 digits long.",
                        "Invalid PIN",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!password.matches("\\d+")) {
                JOptionPane.showMessageDialog(frame,
                        "PIN must contain only digits.",
                        "Invalid PIN",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(frame,
                    "PIN is valid.",
                    "Valid PIN",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // Add components
        frame.add(label);
        frame.add(passwordField);
        frame.add(button);

        frame.setVisible(true);
    }
}
