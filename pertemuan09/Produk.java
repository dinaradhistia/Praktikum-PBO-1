package pertemuan09;

//No. 5 & 6
public class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk(){
        System.out.println("Judul: " + judul + " | Penulis: " + penulis);
    }
}