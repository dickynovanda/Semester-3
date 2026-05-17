package Main.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String[]> dataMahasiswa = new ArrayList<>();
        Set<String> namaTerverifikasi = new HashSet<>();

        while (true) {
            System.out.print("Masukkan Nama (ketik 'selesai' untuk berhenti): ");
            String nama = scanner.nextLine();

            if (nama.equalsIgnoreCase("selesai")) {
                break;
            }

            if (namaTerverifikasi.contains(nama)) {
                System.out.println(" Nama sudah ada! Masukkan nama yang berbeda!\n");
                continue;
            }

            System.out.print("Masukkan Semester: ");
            String semester = scanner.nextLine();

            System.out.print("Masukkan Mata Kuliah: ");
            String mataKuliah = scanner.nextLine();

            dataMahasiswa.add(new String[]{nama, semester, mataKuliah});
            namaTerverifikasi.add(nama);

            System.out.println("✔ Data berhasil disimpan sementara.\n");
        }

        // Menyimpan ke Excel
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Data Mahasiswa");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Nama");
        header.createCell(1).setCellValue("Semester");
        header.createCell(2).setCellValue("Mata Kuliah");

        for (int i = 0; i < dataMahasiswa.size(); i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(dataMahasiswa.get(i)[0]);
            row.createCell(1).setCellValue(dataMahasiswa.get(i)[1]);
            row.createCell(2).setCellValue(dataMahasiswa.get(i)[2]);
        }

        try (FileOutputStream fileOut = new FileOutputStream("data_mahasiswa.xlsx")) {
            workbook.write(fileOut);
            workbook.close();
            System.out.println("📁 Data berhasil disimpan ke file data_mahasiswa.xlsx");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan file!");
            e.printStackTrace();
        }
    }
}
