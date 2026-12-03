package pertemuan08;

//No. 6
//Menghitung rata-rata sejumlah nilai yang dikirim dari konstruktor
public class Ratarata {
    double[] nilai;
    double rataRata;

    public Ratarata(double[] nilai){
        this.nilai = nilai;
    }

    public Ratarata hitungNilai(){
        double total = 0;
        
        for(double n : nilai){
            total += n;
        }
        
        this.rataRata = total / nilai.length;
        
        return this;
    }
}