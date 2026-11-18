package pertemuan06;

//No. 9
public class PerulanganArray {
    int[] age = {12, 4, 5, 2, 6};

    public void tampil() {
        //1. for biasa
        System.out.println("Menggunakan For Biasa");
        System.out.print("[ ");
        for (int i = 0; i < age.length; i++) {
            System.out.print(age[i] + " ");
        }
        System.out.print("]");

        //2. foreach
        System.out.println("\nMenggunakan Foreach");
        System.out.print("[ ");
        for (int umur : age) {
            System.out.print(umur + " ");
        }
        System.out.print("]");
    }
}