package pertemuan10;

//No. 1
public class Segitiga extends Bentuk {
    double alas, tinggi;

    public Segitiga(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas(){
        return 0.5 * alas * tinggi;
    }
}
