package pertemuan10;

//No. 3
public class Komik extends Produk {
    int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis){
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk(){
        return "Komik -> Judul: " + judul + " | Penulis: " + penulis + " | Halaman: " + jumlahHalaman;
    }
}