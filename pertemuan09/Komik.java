package pertemuan09;

//No. 5 & 6
public class Komik extends Produk {
    //No. 5
//    public Komik(String judul, String penulis){
//        super(judul, penulis);
//    }
//
//    @Override
//    public void getInfoProduk(){
//        System.out.println("Komik -> Judul: " + judul + " | Penulis: " + penulis);
//    }
    
    //No. 6
    int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis){
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk(){
        System.out.println("Komik -> Judul: " + judul + " | Penulis: " + penulis + " | Halaman: " + jumlahHalaman + " hal");
    }
}