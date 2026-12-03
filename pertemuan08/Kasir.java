package pertemuan08;

//No. 4
//Program Kasir
public class Kasir {
    double harga;
    int jumlah;
    double diskon;

    //Harga barang saja
    public Kasir(double harga){
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    //Harga barang dan jumlah barang saja
    public Kasir(double harga, int jumlah){
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    //Data lengkap
    public Kasir(double harga, int jumlah, double diskon){
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    public void tampilTotal(){
        double subtotal = harga * jumlah;
        double total = subtotal - (subtotal * (diskon / 100));
        
        System.out.println("Total Bayar: Rp" + total);
    }
}