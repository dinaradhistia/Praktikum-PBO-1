package pertemuan09;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        //No. 1
        System.out.println("1. Macam-macam Hewan Berkaki");
        
        HewanBerkaki hb = new HewanBerkaki();
        hb.tampilJenis();
        hb.tampil();
        
        //No. 2
        System.out.println("\n2. Menghitung Luas Segitiga");
        
        System.out.print("Masukkan nilai alas: ");
        double a = s.nextDouble();
        System.out.print("Masukkan nilai tinggi: ");
        double t = s.nextDouble();
        
        HitungSegitiga hs = new HitungSegitiga(a, t);
        
        System.out.println("Luas segitiga = " + hs.hitungLuas());
        
        //No. 3
        System.out.println("\n3. Menghitung Volume Kubus");
        
        Kubus k = new Kubus();
        System.out.print("Masukkan panjang sisi kubus: ");
        k.setSisi(s.nextDouble());

        System.out.println("Volume Kubus: " + k.hitungVolume());
        
        //No. 4
        System.out.println("\n4. Hewan dan Kucing");
        
        Kucing kcg = new Kucing();
        kcg.nama = "Aaru";

        System.out.println("Nama Hewan: " + kcg.display());
        kcg.makan();
        
        //No. 5
        System.out.println("\n5. Produk, Komik, dan Games");
        
//        Komik kmk = new Komik("Kusuriya no Hitorigoto", "Natsu Hyuga");
//        Games gms = new Games("Valorant", "Riot Games");
//
//        kmk.getInfoProduk();
//        gms.getInfoProduk();
        
        //No. 6
        System.out.println("\n6. Pengembangan No. 5");
        
        Komik kmk2 = new Komik(210, "Yuukoku no Moriarty", "Ryosuke Takeuchi");
        Games gms2 = new Games(120, "Elden Ring", "Hidetaka Miyazaki");

        kmk2.getInfoProduk();
        gms2.getInfoProduk();
    }
}