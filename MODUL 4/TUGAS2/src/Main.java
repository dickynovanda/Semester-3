import java.text.NumberFormat;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah uang: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // clear buffer

        System.out.print("Masukkan tanggal (dd-MM-yyyy): ");
        String tglInput = scanner.nextLine();

        Date date = null;
        try {
            date = new SimpleDateFormat("dd-MM-yyyy").parse(tglInput);
        } catch (ParseException e) {
            System.out.println("Format tanggal salah!");
            return;
        }

        Locale[] locales = {
                new Locale("id", "ID"),
                new Locale("ja", "JP"),
                new Locale("en", "US")
        };

        for (Locale locale : locales) {
            System.out.println("\n=== Locale: " + locale.toString() + " ===");

            System.out.println("Country: " + locale.getDisplayCountry(locale));

            // Informasi mata uang
            Currency currency = Currency.getInstance(locale);
            System.out.println("Currency Code: " + currency.getCurrencyCode());
            System.out.println("Currency Symbol: " + currency.getSymbol(locale));

            // Format uang
            NumberFormat nf = NumberFormat.getCurrencyInstance(locale);
            String formattedCurrency = nf.format(amount);
            System.out.println("Formatted currency: " + formattedCurrency);

            // Format tanggal
            DateFormat df = DateFormat.getDateInstance(DateFormat.LONG, locale);
            String formattedDate = df.format(date);
            System.out.println("Formatted date: " + formattedDate);
        }

        scanner.close();
    }
}
