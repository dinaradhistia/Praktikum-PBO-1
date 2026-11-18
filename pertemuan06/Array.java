package pertemuan06;

import java.util.Scanner;
import java.util.Arrays;

//No. 3
public class Array {
    public void proses() {
        Scanner s = new Scanner(System.in);

        //a. Memasukkan jumlah elemen array satu dimensi
        System.out.print("a). Masukkan jumlah elemen array: ");
        int n = s.nextInt();
        int[] data = new int[n];

        //b. Memasukkan nilai elemen sesuai dengan jumlah elemennya
        System.out.println("b). Masukkan Nilai elemen array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen indeks ke-" + i + ": ");
            data[i] = s.nextInt();
        }

        //c. Menampilkan nilai terbesar & terkecil dari elemen yang telah diinputkan serta posisi indeks-nya
        int max = data[0], idxMax = 0;
        int min = data[0], idxMin = 0;
        int total = 0;
        int totalIndeksGenap = 0;

        for (int i = 0; i < n; i++) {
            if (data[i] > max) {
                max = data[i];
                idxMax = i;
            }
            
            if (data[i] < min) {
                min = data[i];
                idxMin = i;
            }
            
            //d. Menjumlahkan semua data array
            total += data[i];

            //f. Menjumlahkan elemen berindeks genap (NPM ganjil)
            if (i % 2 == 0) {
                totalIndeksGenap += data[i];
            }
        }

        //d. Menghitung nilai rata-rata
        double rataRata = (double) total / n;

        //g. Mengecek hasil penjumlahan dari langkah f, apakah bernilai ganjil atau genap
        String cek = (totalIndeksGenap % 2 == 0) ? "Genap" : "Ganjil";

        //h. Mengurutkan elemen array
        Arrays.sort(data);
        
        System.out.println("c). Nilai terbesar             : " + max + ", berada pada indeks ke-" + idxMax);
        System.out.println("    Nilai terkecil             : " + min + ", berada pada indeks ke-" + idxMin);
        System.out.println("d). Total semua data           : " + total);
        System.out.println("    Nilai rata-rata            : " + rataRata);
        System.out.println("f). Jumlah elemen indeks genap : " + totalIndeksGenap);
        System.out.println("g). Hasil penjumlahan          : " + cek);
        System.out.println("h). Array setelah diurutkan    : " + Arrays.toString(data));
    }
}