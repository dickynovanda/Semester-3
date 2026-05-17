import javax.swing.*;
import java.awt.*;

public class FormPembelianFrame extends JFrame {

    JComboBox<String> cbJenis, cbKelamin;
    JTextField tfJumlah;
    JLabel lblHarga, lblTotal;

    DashboardFrame dashboard;
    int rowIndex;

    public FormPembelianFrame(DashboardFrame dashboard, int rowIndex) {
        this.dashboard = dashboard;
        this.rowIndex = rowIndex;

        setTitle(rowIndex == -1 ? "Tambah Data Pembelian" : "Update Data Pembelian");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 14, 14));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        cbJenis = new JComboBox<>(new String[]{
                "-- Pilih --", "Limousin", "Simental", "Brahman"
        });
        cbKelamin = new JComboBox<>(new String[]{
                "-- Pilih --", "Jantan", "Betina"
        });

        tfJumlah = new JTextField();
        lblHarga = label("Rp 0");
        lblTotal = label("Rp 0");

        JButton btnSave = new JButton(rowIndex == -1 ? "Simpan" : "Update");
        btnSave.setPreferredSize(new Dimension(200, 45));
        btnSave.setBackground(new Color(60, 120, 200));
        btnSave.setForeground(Color.BLACK);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSave.setFocusPainted(false);

        cbJenis.setFont(font);
        cbKelamin.setFont(font);
        tfJumlah.setFont(font);

        cbJenis.addActionListener(e -> hitungHarga());
        cbKelamin.addActionListener(e -> hitungHarga());
        tfJumlah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                hitungTotal();
            }
        });

        btnSave.addActionListener(e -> simpan());

        panel.add(label("Jenis Sapi")); panel.add(cbJenis);
        panel.add(label("Jenis Kelamin")); panel.add(cbKelamin);
        panel.add(label("Harga")); panel.add(lblHarga);
        panel.add(label("Jumlah")); panel.add(tfJumlah);
        panel.add(label("Total Harga")); panel.add(lblTotal);
        panel.add(new JLabel()); panel.add(btnSave);

        add(panel);

        if (rowIndex != -1) loadData();

        setVisible(true);
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.BLACK);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return lbl;
    }

    private void hitungHarga() {
        String j = cbJenis.getSelectedItem().toString();
        String k = cbKelamin.getSelectedItem().toString();
        int h = 0;

        if (j.equals("Limousin") && k.equals("Jantan")) h = 25000000;
        else if (j.equals("Limousin") && k.equals("Betina")) h = 23000000;
        else if (j.equals("Simental") && k.equals("Jantan")) h = 27000000;
        else if (j.equals("Simental") && k.equals("Betina")) h = 25000000;
        else if (j.equals("Brahman") && k.equals("Jantan")) h = 24000000;
        else if (j.equals("Brahman") && k.equals("Betina")) h = 22000000;

        lblHarga.setText("Rp " + h);
        hitungTotal();
    }

    private void hitungTotal() {
        try {
            int harga = Integer.parseInt(lblHarga.getText().replace("Rp ", ""));
            int jumlah = Integer.parseInt(tfJumlah.getText());
            lblTotal.setText("Rp " + (harga * jumlah));
        } catch (Exception e) {
            lblTotal.setText("Rp 0");
        }
    }

    private void loadData() {
        cbJenis.setSelectedItem(dashboard.model.getValueAt(rowIndex, 0));
        cbKelamin.setSelectedItem(dashboard.model.getValueAt(rowIndex, 1));
        lblHarga.setText(dashboard.model.getValueAt(rowIndex, 2).toString());
        tfJumlah.setText(dashboard.model.getValueAt(rowIndex, 3).toString());
        lblTotal.setText(dashboard.model.getValueAt(rowIndex, 4).toString());
    }

    private void simpan() {
        Object[] data = {
                cbJenis.getSelectedItem(),
                cbKelamin.getSelectedItem(),
                lblHarga.getText(),
                tfJumlah.getText(),
                lblTotal.getText()
        };

        if (rowIndex == -1)
            dashboard.model.addRow(data);
        else
            for (int i = 0; i < data.length; i++)
                dashboard.model.setValueAt(data[i], rowIndex, i);

        DataHelper.saveData(dashboard.model);
        dispose();
    }
}
