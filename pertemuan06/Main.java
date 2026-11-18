package pertemuan06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        //No. 1
        System.out.println("1. Variasi Array");
        VariasiArray va = new VariasiArray();
        va.tampil();
        
        //No. 2
        System.out.println("\n2.  Ubah Nilai Array pada Index ke-1");
        UbahNilaiArray una = new UbahNilaiArray();
        System.out.print("Data array sebelum diubah: ");
        una.tampil();
        System.out.print("Masukkan mobil pengganti Suzuki: ");
        String ganti = s.nextLine();
        una.ubahNilai(ganti);
        System.out.print("Data array setelah diubah: ");
        una.tampil();
        
        //No. 3
        System.out.println("\n3. Membangkitkan Variabel Array");
        Array a = new Array();
        a.proses();
        
        //No. 4
        System.out.println("\n4. Daftar Nilai Mahasiswa");
        Mahasiswa m = new Mahasiswa();
        m.proses();
        
        //No. 5
        System.out.println("\n5. Penjumlahan Matriks");
        PenjumlahanMatriks pm = new PenjumlahanMatriks();
        pm.proses();
        
        //No. 6
        System.out.println("\n6. Rata-rata Sekelompok Bilangan");
        RataRataBilangan rrb = new RataRataBilangan();
        rrb.proses();
        
        //No. 7
        System.out.println("\n7. Thread Pewaris");
        ThreadPewaris tp = new ThreadPewaris();
        tp.start();

        //No. 8
        System.out.println("\n8. Multithread");
        for (int i = 1; i <= 9; i++) {
            Multithread mt = new Multithread("Thread-" + i);
            mt.start();
        }
        
        //No. 9
        System.out.println("\n9. Dua Macam Perulangan Array");
        PerulanganArray pa = new PerulanganArray();
        pa.tampil();

        //No. 10
        System.out.println("\n10. Array Campuran");
        ArrayCampuran ac = new ArrayCampuran();
        ac.tampil();
    }
}