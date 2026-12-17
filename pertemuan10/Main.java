package pertemuan10;



public class Main {
    public static void main(String[] args) {
        //No. 1
        System.out.println("1");
        
        Bentuk pp = new PersegiPanjang(10, 5);
        Bentuk bs = new BujurSangkar(6);
        Bentuk sg = new Segitiga(8, 4);
        Bentuk lg = new Lingkaran(7);

        System.out.println("Luas Persegi Panjang : " + pp.luas());
        System.out.println("Luas Bujur Sangkar   : " + bs.luas());
        System.out.println("Luas Segitiga        : " + sg.luas());
        System.out.println("Luas Lingkaran       : " + lg.luas());
        
        //No. 2
        System.out.println("\n2");
        
        UniversitasCianjur uc = new UniversitasCianjur();
        uc.tampilData();
        
        //No. 3
        System.out.println("\n3, 4, 5, 6");
        
        Komik kmk = new Komik(210, "Naruto", "Masashi Kishimoto");
        Games gms = new Games(120, "Elden Ring", "Hidetaka Miyazaki");

        System.out.println(kmk.getInfoProduk());
        System.out.println(gms.getInfoProduk());
        
        //No. 7
        System.out.println("\n7");
        
        Mobil mbl = new Mobil();
        mbl.model = "Darat";
        mbl.nama = "Avanza";
        mbl.jenis = "MPV";
        mbl.informasi();

        Pesawat psw = new Pesawat();
        psw.model = "Udara";
        psw.nama = "Boeing 737";
        psw.jenis = "Komersial";
        psw.informasi();

        KapalLaut kl = new KapalLaut();
        kl.model = "Laut";
        kl.nama = "KM Kelud";
        kl.jenis = "Penumpang";
        kl.informasi();
    }
}