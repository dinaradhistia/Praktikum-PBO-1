package pertemuan09;

//No. 5 & 6
public class Games extends Produk {
    //No. 5
//    public Games(String judul, String penulis){
//        super(judul, penulis);
//    }
//
//    @Override
//    public void getInfoProduk(){
//        System.out.println("Games -> Judul: " + judul + " | Penulis: " + penulis);
//    }
    
    //No. 6
    int waktuMain;

    public Games(int waktuMain, String judul, String penulis){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk(){
        System.out.println("Games -> Judul: " + judul + " | Penulis: " + penulis + " | Waktu Main: " + waktuMain + " jam");
    }
}