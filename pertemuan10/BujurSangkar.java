package pertemuan10;

//No. 1
public class BujurSangkar extends Bentuk {
    double sisi;

    public BujurSangkar(double sisi){
        this.sisi = sisi;
    }

    @Override
    public double luas(){
        return sisi * sisi;
    }
}