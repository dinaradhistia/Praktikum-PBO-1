package pertemuan10;

//No. 3
//public class Produk {
//    String judul;
//    String penulis;
//
//    public Produk(String judul, String penulis){
//        this.judul = judul;
//        this.penulis = penulis;
//    }
//
//    public String getInfoProduk(){
//        return "Judul: " + judul + " | Penulis: " + penulis;
//    }
//}

//No, 4
//public class Produk {
//    protected String judul;
//    protected String penulis;
//
//    public Produk(String judul, String penulis){
//        this.judul = judul;
//        this.penulis = penulis;
//    }
//
//    public String getInfoProduk(){
//        return "Judul: " + judul + " | Penulis: " + penulis;
//    }
//}

//No. 5
//public class Produk {
//    protected String judul;
//    protected String penulis;
//
//    public Produk(String judul, String penulis){
//        this.judul = judul;
//        this.penulis = penulis;
//    }
//
//    public void setJudul(String judul){
//        this.judul = judul;
//    }
//
//    public String getJudul(){
//        return judul;
//    }
//
//    public void setPenulis(String penulis){
//        this.penulis = penulis;
//    }
//
//    public String getPenulis(){
//        return penulis;
//    }
//
//    public String getInfoProduk(){
//        return "Judul: " + judul + " | Penulis: " + penulis;
//    }
//}

//No. 6
public abstract class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul){
        this.judul = judul;
    }

    public String getJudul(){
        return judul;
    }

    public void setPenulis(String penulis){
        this.penulis = penulis;
    }

    public String getPenulis(){
        return penulis;
    }

    public abstract String getInfoProduk();
}