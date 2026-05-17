import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int pilihan;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Menghasilkan Bilangan Bulat Acak");
            System.out.println("2. Mengambil Karakter Acak dari String");
            System.out.println("3. Keluar");
            System.out.print("Pilihan: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1 -> {
                    System.out.print("Masukkan nilai minimum: ");
                    int min = input.nextInt();
                    System.out.print("Masukkan nilai maksimum: ");
                    int max = input.nextInt();

                    if (min > max) {
                        System.out.println("Nilai minimum tidak boleh lebih besar dari maksimum!");
                    } else {
                        int bilanganAcak = random.nextInt(max - min + 1) + min;
                        System.out.printf("Bilangan bulat acak antara %d dan %d: %d%n", min, max, bilanganAcak);
                    }
                }

                case 2 -> {
                    input.nextLine();
                    System.out.print("Masukkan sebuah kata/kalimat: ");
                    String teks = input.nextLine();

                    if (teks.isEmpty()) {
                        System.out.println("String kosong, tidak bisa memilih karakter acak!");
                    } else {
                        int index = random.nextInt(teks.length());
                        char karakter = teks.charAt(index);
                        System.out.println("Karakter acak dari string: " + karakter);
                    }
                }

                case 3 -> System.out.println("   Keluar dari program. ");
                default -> System.out.println("Pilihan tidak valid! Silakan pilih 1 - 3.");
            }

        } while (pilihan != 3);

        input.close();
    }
}
