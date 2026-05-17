import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DefaultTableModel model;
    public JTable table;

    Color BG = new Color(245, 245, 245);
    Color BTN = new Color(60, 120, 200);

    public DashboardFrame() {
        setTitle("Sistem Pembelian Sapi");
        setSize(1000, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        JLabel title = new JLabel("SISTEM PEMBELIAN HEWAN TERNAK SAPI");
        title.setForeground(Color.BLACK);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        main.add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Jenis Sapi", "Jenis Kelamin", "Harga", "Jumlah", "Total"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(34);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(Color.BLACK);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(220, 230, 250));
        table.setSelectionForeground(Color.BLACK);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setBackground(new Color(230, 230, 230));

        JScrollPane scroll = new JScrollPane(table);
        main.add(scroll, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(BG);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton btnAdd = bigButton("Tambah Data");
        JButton btnUpdate = bigButton("Update Data");
        JButton btnDelete = bigButton("Hapus Data");

        btnAdd.addActionListener(e -> new FormPembelianFrame(this, -1));
        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
                return;
            }
            new FormPembelianFrame(this, row);
        });
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            model.removeRow(row);
            DataHelper.saveData(model);
        });

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);

        main.add(btnPanel, BorderLayout.SOUTH);
        add(main);

        DataHelper.loadData(model);

        setVisible(true);
    }

    private JButton bigButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(220, 50));
        btn.setBackground(BTN);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        return btn;
    }
}
