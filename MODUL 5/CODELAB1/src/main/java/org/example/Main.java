package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String[]> dataBaru = new ArrayList<>();
        HashSet<String> usedNames = new HashSet<>();

        File file = new File("src/main/resources/data_mahasiswa.xlsx");

        System.out.println("Masukkan data mahasiswa. Ketik 'selesai' pada nama untuk mengakhiri");
        System.out.println();

        while (true) {
            System.out.print("Masukkan Nama: ");
            String nama = sc.nextLine();

            if (nama.equalsIgnoreCase("selesai")) {
                System.out.println("Terima kasih !");
                break;
            }

            if (usedNames.contains(nama)) {
                System.out.println("Nama sudah digunakan ! Masukkan nama yang berbeda !");
                System.out.println();
                continue;
            }

            usedNames.add(nama);

            System.out.print("Masukkan Semester: ");
            String semester = sc.nextLine();

            System.out.print("Masukkan Mata Kuliah: ");
            String matkul = sc.nextLine();

            dataBaru.add(new String[]{nama, semester, matkul});

            System.out.println("Data berhasil disimpan ke dalam file data_mahasiswa.xlsx");
            System.out.println();
        }

        // PROSES SIMPAN
        try {

            Workbook workbook;
            Sheet sheet;
            int lastRow = 0;

            if (file.exists()) {

                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
                lastRow = sheet.getLastRowNum() + 1; // baris mulai append
                fis.close();
            } else {
                // Jika belum ada → buat file baru
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Mahasiswa");


                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("Nama");
                header.createCell(1).setCellValue("Semester");
                header.createCell(2).setCellValue("Mata Kuliah");

                lastRow = 1; // data dimulai setelah header
            }

            // TULIS DATA BARU (APPEND)
            for (String[] rowData : dataBaru) {
                Row row = sheet.createRow(lastRow++);
                row.createCell(0).setCellValue(rowData[0]);
                row.createCell(1).setCellValue(rowData[1]);
                row.createCell(2).setCellValue(rowData[2]);
            }

            // Simpan file
            FileOutputStream fos = new FileOutputStream(file);
            workbook.write(fos);
            fos.close();
            workbook.close();

        } catch (Exception e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }

        sc.close();
    }
}