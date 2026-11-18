package pertemuan06;

//No. 2
public class UbahNilaiArray {
    String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

    public void tampil() {
        for (int i = 0; i < mobil.length; i++) {
            System.out.print(mobil[i] + " ");
        }
        System.out.println();
    }

    public void ubahNilai(String mobilBaru) {
        mobil[1] = mobilBaru;
    }
}