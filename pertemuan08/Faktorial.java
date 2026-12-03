package pertemuan08;

//No. 1
//Menentukan nilai faktorial
public class Faktorial {
    public int hitung(int n){
        int hasil = 1;
        
        for(int i = 1; i <= n; i++){
            hasil *= i;
        }
        
        return hasil;
    }
}