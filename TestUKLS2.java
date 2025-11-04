import java.util.Scanner;

public class TestUKLS2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

       // Meminta input dari pengguna
        System.out.print("Masukkan bilangan bulat positif: ");
        int n = input.nextInt();

        // Validasi input
        if (n < 0) {
            System.out.println("Bilangan harus positif!");
        } else {
            long faktorial = 1;

            // Perulangan untuk menghitung faktorial
            for (int i = 1; i <= n; i++) {
                faktorial *= i;
            }

            // Menampilkan hasil
            System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
        }
    }
}