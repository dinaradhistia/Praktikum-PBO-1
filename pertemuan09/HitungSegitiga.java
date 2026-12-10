package pertemuan09;

//No. 2
public class HitungSegitiga extends Segitiga {
    public HitungSegitiga(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    public double hitungLuas(){
        return 0.5 * alas * tinggi;
    }
}