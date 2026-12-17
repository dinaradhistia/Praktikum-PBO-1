package pertemuan10;

//No. 3
public class Games extends Produk {
    int waktuMain;

    public Games(int waktuMain, String judul, String penulis){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk(){
        return "Games -> Judul: " + judul + " | Penulis: " + penulis + " | Waktu Main: " + waktuMain + " jam";
    }
}