package pertemuan10;

//No. 1
public class Lingkaran extends Bentuk {
    double r;

    public Lingkaran(double r){
        this.r = r;
    }

    @Override
    public double luas(){
        return 3.14 * r * r;
    }   
}