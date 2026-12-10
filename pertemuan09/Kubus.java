package pertemuan09;

//No. 3
public class Kubus {
    private double sisi;

    public void setSisi(double sisi){
        this.sisi = sisi;
    }

    public double getSisi(){
        return sisi;
    }

    public double hitungVolume(){
        return sisi * sisi * sisi;
    }
}