package pertemuan07;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        //No. 1
        //Class: cetakan/blueprint
        //Object: hasil nyata dari cetakan
        //Mekanisme sebuah kelas menjadi sebuah objek:
        //1). Deklarasi: menyiapkan variabel dengan tipe data berupa nama class
        //2). Instansiasi: menggunakan kata kunci new
        //3). Inisialisasi: memanggil constructor (method khusus yang namanya sama dengan nama class)
        
        //Contoh program menggunakan class Mahasiswa:
        System.out.println("1. Output dari Program Mekanisme Kelas menjadi Objek");
        
        Mahasiswa m = new Mahasiswa();
        
        m.nama = "Dinar";
        m.npm = "5520125013";
        m.kelas = "IF A 25";
        
        m.tampil();
        
        //No. 2
        System.out.println("\n2. Menghitung Keliling Persegi Panjang");
        
        PersegiPanjang pp = new PersegiPanjang();
        
        pp.panjang = 7;
        pp.lebar = 10;
        
        System.out.println("Panjang : " + pp.panjang);
        System.out.println("Lebar   : " + pp.lebar);
        System.out.println("Keliling persegi panjang = " + pp.keliling());
        
        //No. 3
        System.out.println("\n3. Trik Menebak Bulan dan Tanggal Lahir");
        
        TrikLahir tl = new TrikLahir();
        
        System.out.print("Masukkan bulan lahir (1-12)   : ");
        int bulanLahir = s.nextInt();
        
        System.out.print("Masukkan tanggal lahir (1-31) : ");
        int tanggalLahir = s.nextInt();

        int hasil = tl.hitungTrikLahir(bulanLahir, tanggalLahir);
        
        System.out.println("Hasil akhir: " + hasil);
        
        //No. 4
        System.out.println("\n4. Menampilkan Teks Sumpah Pemuda");
        
        SumpahPemuda sp = new SumpahPemuda();
        
        sp.sumpahPertama();
        sp.sumpahKedua();
        sp.sumpahKetiga();
        
        //No. 5
        System.out.println("\n5. Program Rekursif");
        
        Rekursif r = new Rekursif();

        System.out.print("Masukkan angka faktorial: ");
        int angka = s.nextInt();

        System.out.println("Hasil faktorial dari " + angka + " adalah: " + r.hitungFaktorial(angka));
        
        //No. 6
        //Hubungan yang ada di Civitas Akademika Fakultas Teknik adalah Agregasi (has-a)
        //Civitas Akademika Fakultas Teknik memiliki dosen, mahasiswa, dan staff di dalamnya
        //Namun, dosen, mahasiswa, dan staff akan tetap ada meskipun tidak ada Fakultas Teknik
        
        //Kode program:
        System.out.println("\n6. Civitas Akademika Fakultas Teknik");
        
        Dosen dsn = new Dosen("Dr. Ratio");
        Mhs mhs = new Mhs("Cyno");
        Staff stf = new Staff("Alyosha");

        Civitas ft = new Civitas(dsn, mhs, stf);
        ft.tampilCivitas();
        
        //No. 7
        System.out.println("\n7. Biodata Mahasiswa");
        
        DataMahasiswa dm = new DataMahasiswa();
        
        s.nextLine();

        System.out.print("Masukkan Nama  : ");
        String namaInput = s.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npmInput = s.nextLine();

        System.out.print("Masukkan Kelas : ");
        String kelasInput = s.nextLine();

        dm.setData(namaInput, npmInput, kelasInput);
        dm.tampilData();
    }
}