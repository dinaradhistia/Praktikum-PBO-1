package pertemuan10;

//No. 1
public class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    public PersegiPanjang(double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas(){
        return panjang * lebar;
    }
}