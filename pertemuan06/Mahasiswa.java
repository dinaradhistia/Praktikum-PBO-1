package pertemuan06;

import java.util.Scanner;

//No. 4
public class Mahasiswa {
    public void proses() {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = s.nextInt();
        s.nextLine();

        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];
        String[] status = new String[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = s.nextLine();
            System.out.print("Nilai: ");
            nilai[i] = s.nextInt();
            s.nextLine();

            if (nilai[i] <= 50) {
                status[i] = "Tidak Lulus";
            } else {
                status[i] = "Lulus";
            }
        }

        System.out.println("\n\t\tDaftar Nilai Mahasiswa");
        System.out.println("---------------------------------------------------------");
        System.out.println("No\tNama\t\tNilai\t\tStatus");
        System.out.println("---------------------------------------------------------");
        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t\t" + status[i]);
        }
    }
}