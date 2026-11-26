package pertemuan07;

//No. 5
//Program memanggil dirinya sendiri (rekursif)
public class Rekursif {
    public int hitungFaktorial(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        else{
            return n * hitungFaktorial(n - 1);
        }
    }
}