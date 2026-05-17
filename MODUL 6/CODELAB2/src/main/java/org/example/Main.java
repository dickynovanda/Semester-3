package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        // FRAME UTAMA
        JFrame frame = new JFrame("Library Book List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLayout(new BorderLayout());

        // DATA
        String[][] data = {
                {"1", "Naruto", "Masashi Kishimoto", "1999"},
                {"2", "One Piece", "Eiichiro Oda", "1997"},
                {"3", "Attack on Titan", "Hajime Isayama", "2009"},
                {"4", "Demon Slayer", "Koyoharu Gotouge", "2016"},
                {"5", "Jujutsu Kaisen", "Gege Akutami", "2018"}
        };

        String[] columns = {"Book ID", "Title", "Author", "Year"};

        // MODEL DAN TABEL
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);

        // AGAR BISA DISCROLL
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        // PANEL INPUT
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // FIELD INPUT
        JTextField idField = new JTextField(20);
        JTextField titleField = new JTextField(20);
        JTextField authorField = new JTextField(20);
        JTextField yearField = new JTextField(20);

        // LABEL + FIELD
        panel.add(new JLabel("Book ID:"));
        panel.add(idField);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);

        // TOMBOL ADD
        JButton addButton = new JButton("Add Book");
        addButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));  // spasi
        panel.add(addButton);

        // MASUKKAN PANEL KE ATAS FRAME
        frame.add(panel, BorderLayout.NORTH);

        // AKSI KETIKA TOMBOL DIKLIK
        addButton.addActionListener(e -> {
            String id = idField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            String year = yearField.getText();

            // validasi input kosong
            if (id.isEmpty() || title.isEmpty() || author.isEmpty() || year.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "All fields must be filled!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Tambah ke tabel
            model.addRow(new Object[]{id, title, author, year});

            // Reset field setelah input
            idField.setText("");
            titleField.setText("");
            authorField.setText("");
            yearField.setText("");
        });

        // TAMPILKAN FRAME
        frame.setVisible(true);
    }
}
