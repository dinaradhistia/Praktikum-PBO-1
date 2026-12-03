package pertemuan08;

//No. 7
//Menampilkan barisan angka dengan pass-by-references
public class BarisanAngka {
    public void buatBarisan(int[] arr){
        int nilai = 6;
        
        for(int i = 0; i < arr.length; i++){
            arr[i] = nilai;
            nilai *= 2;
        }
    }
}