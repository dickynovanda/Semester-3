import java.io.*;
import javax.swing.table.DefaultTableModel;

public class DataHelper {

    private static final String FILE_NAME = "data_pembelian.txt";

    public static void loadData(DefaultTableModel model) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                model.addRow(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveData(DefaultTableModel model) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(
                        model.getValueAt(i, 0) + "|" +
                                model.getValueAt(i, 1) + "|" +
                                model.getValueAt(i, 2) + "|" +
                                model.getValueAt(i, 3) + "|" +
                                model.getValueAt(i, 4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
