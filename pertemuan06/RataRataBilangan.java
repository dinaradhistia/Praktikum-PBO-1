package pertemuan06;

import java.util.InputMismatchException;
import java.util.Scanner;

//No. 6
public class RataRataBilangan {
    public void proses() {
        Scanner s = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah bilangan: ");
            int n = s.nextInt();
            double[] angka = new double[n];
            double total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                angka[i] = s.nextDouble();
                total += angka[i];
            }

            System.out.println("Rata-rata: " + (total / n));

        } catch (InputMismatchException e) {
            System.out.println("Error: Input yang dimasukkan bukan bilangan/angka!");
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}