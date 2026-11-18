package pertemuan06;

//No. 1
public class VariasiArray {
    public void tampil() {
        //Variasi 1: Deklarasi & inisialisasi langsung
        int[] angka1 = {10, 20, 30};

        //Variasi 2: Deklarasi dengan keyword 'new' beserta ukuran
        int[] angka2 = new int[3];
        angka2[0] = 40;
        angka2[1] = 50;
        angka2[2] = 60;

        //Variasi 3: Kurung siku setelah nama variabel
        int angka3[] = new int[]{70, 80, 90};

        //Variasi 1
        System.out.print("Variasi 1 : ");
        for (int a : angka1) {
            System.out.print(a + " ");
        }
        System.out.println();

        //Variasi 2
        System.out.print("Variasi 2 : ");
        for (int b : angka2) {
            System.out.print(b + " ");
        }
        System.out.println();

        //Variasi 3
        System.out.print("Variasi 3 : ");
        for (int c : angka3) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}