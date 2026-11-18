package pertemuan06;

import java.util.Scanner;

//No. 5
public class PenjumlahanMatriks {
    public void proses() {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris matriks: ");
        int baris = s.nextInt();
        System.out.print("Masukkan jumlah kolom matriks: ");
        int kolom = s.nextInt();

        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];

        System.out.println("\nMatriks A");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("A [" + i + "][" + j + "] = ");
                matriksA[i][j] = s.nextInt();
            }
        }

        System.out.println("\nMatriks B");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("B [" + i + "][" + j + "] = ");
                matriksB[i][j] = s.nextInt();
            }
        }

        System.out.println("\nHasil Penjumlahan Matriks");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
                System.out.print(hasil[i][j] + "\t");
            }
            System.out.println();
        }
    }
}