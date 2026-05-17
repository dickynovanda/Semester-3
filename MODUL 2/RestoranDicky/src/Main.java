import java.util.Scanner;

public class Main {
    // Atribut menu
    private static final String[] MENU = {"Nasi Goreng", "Mie Ayam", "Sate Ayam", "Es Teh"};
    private static final double[] HARGA = {20000, 15000, 25000, 5000};

    // Method utama
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan, jumlah;
        double total;

        System.out.println("=== SELAMAT DATANG DI RESTORAN LEZAT ===");
        tampilkanMenu();

        System.out.print("Pilih nomor menu: ");
        pilihan = input.nextInt();

        if (pilihan < 1 || pilihan > MENU.length) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Masukkan jumlah pesanan: ");
        jumlah = input.nextInt();

        //Bagian rumus perhitungan — nanti akan kita jadikan Live Template
        double subtotal = hitungSubtotal(HARGA[pilihan - 1], jumlah);
        double pajak = subtotal * 0.1;
        total = subtotal + pajak;

        tampilkanNota(MENU[pilihan - 1], jumlah, subtotal, pajak, total);
    }

    // Method menampilkan menu
    private static void tampilkanMenu() {
        System.out.println("\nMenu Hari Ini:");
        for (int i = 0; i < MENU.length; i++) {
            System.out.printf("%d. %-15s Rp %.0f%n", i + 1, MENU[i], HARGA[i]);
        }
    }

    // Method menghitung subtotal
    private static double hitungSubtotal(double harga, int jumlah) {
        return harga * jumlah;
    }

    int pilihan;
    double jumlah;
    double subtotal = HARGA[pilihan - 1] * jumlah;
    double pajak = subtotal * 0.1;
    double total = subtotal + pajak;


    
    
    // Method menampilkan nota
    private static void tampilkanNota(String namaMenu, int jumlah, double subtotal, double pajak, double total) {
        System.out.println("\n=== NOTA PEMESANAN ===");
        System.out.printf("Menu     : %s%n", namaMenu);
        System.out.printf("Jumlah   : %d%n", jumlah);
        System.out.printf("Subtotal : Rp %.0f%n", subtotal);
        System.out.printf("Pajak 10%%: Rp %.0f%n", pajak);
        System.out.printf("Total    : Rp %.0f%n", total);
        System.out.println("=========================");
    }
}
