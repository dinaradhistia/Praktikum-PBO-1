package pertemuan08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        //No. 1
        System.out.println("1. Menentukan Nilai Faktorial");
        
        Faktorial f = new Faktorial();
        
        System.out.print("Masukkan angka faktorial: ");
        int n = s.nextInt();
        
        System.out.println("Hasil: " + f.hitung(n));
        
        //No. 2
        System.out.println("\n2. Menentukan Nilai Berpangkat");
        
        Pangkat p = new Pangkat();
        
        System.out.print("Masukkan angka   : ");
        int a = s.nextInt();
        
        System.out.print("Masukkan pangkat : ");
        int b = s.nextInt();
        
        System.out.println("Hasil: " + p.hitung(a, b));
        
        //No. 3
        System.out.println("\n3. Mengubah Bilangan Bulat menjadi Bilangan Biner");
        
        KonversiBiner kb = new KonversiBiner();
        
        System.out.print("Masukkan bilangan bulat: ");
        int bil = s.nextInt();
        
        System.out.println("Bentuk biner: " + kb.keBiner(bil));
        
        //No. 4
        System.out.println("\n4. Program Kasir");
        
        Kasir k1 = new Kasir(50000);
        k1.tampilTotal();

        Kasir k2 = new Kasir(50000, 3);
        k2.tampilTotal();

        Kasir k3 = new Kasir(50000, 3, 10);
        k3.tampilTotal();
        
        //No. 5
        System.out.println("\n5. Menentukan Luas dari sebuah Bidang");
        
        LuasBidang luar = new LuasBidang(10, 5);
        LuasBidang dalam = new LuasBidang(8, 4);

        System.out.println("Luas bidang hitam: " + luar.hitungBidangHitam(dalam));
        
        //No. 6
        System.out.println("\n6. Menghitung Rata-rata");
        
        double[] daftarNilai = {80, 90, 85, 95};
        
        Ratarata rr = new Ratarata(daftarNilai);

        Ratarata hasil = rr.hitungNilai();
        System.out.println("Rata-rata nilai: " + hasil.rataRata);
        
        //No. 7
        System.out.println("\n7. Menampilkan Barisan Angka dengan Konsep pass-by-references");
        
        int[] data = new int[5];
        BarisanAngka ba = new BarisanAngka();

        ba.buatBarisan(data);

        System.out.print("Barisan angka: ");
        for(int d : data){
            System.out.print(d + " ");
        }
        System.out.println();
    }
}