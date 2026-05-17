import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = input.nextLine();

        String[] kata = kalimat.split(" ");
        if (kata.length >= 2) {
            System.out.println("Kata kedua: " + kata[1]);
        } else {
            System.out.println("Kalimat terlalu pendek untuk mengambil kata kedua.");
        }

        String kapital = kalimat.toUpperCase();
        System.out.println("Huruf kapital: " + kapital);

        if (kalimat.toLowerCase().contains("java")) {
            System.out.println("Kalimat mengandung kata 'java'.");
        } else {
            System.out.println("Kalimat tidak mengandung kata 'java'.");
        }

        System.out.print("Tambahkan kata baru di akhir kalimat: ");
        String tambahan = input.nextLine();
        String gabungan = kalimat + " " + tambahan;
        System.out.println("Kalimat baru: " + gabungan);

        StringBuilder sb = new StringBuilder(gabungan);
        String dibalik = sb.reverse().toString();
        System.out.println("Kalimat dibalik: " + dibalik);
    }
}
