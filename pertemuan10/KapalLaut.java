package pertemuan10;

//No. 7
public class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    @Override
    public void informasi(){
        System.out.println("--- Informasi Kapal Laut ---");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}