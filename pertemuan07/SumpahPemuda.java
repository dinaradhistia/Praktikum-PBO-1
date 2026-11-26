package pertemuan07;

//No. 4
//Menampilkan teks Sumpah Pemuda
public class SumpahPemuda {
    String kalimatAwal;

    //Constructor
    public SumpahPemuda(){
        kalimatAwal = "Kami putra dan putri Indonesia";
    }

    public void sumpahPertama(){
        System.out.println(kalimatAwal);
        System.out.println("mengaku bertumpah darah yang satu, tanah air Indonesia.");
    }

    public void sumpahKedua(){
        System.out.println(kalimatAwal);
        System.out.println("mengaku berbangsa yang satu, bangsa Indonesia.");
    }

    public void sumpahKetiga(){
        System.out.println(kalimatAwal);
        System.out.println("menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}