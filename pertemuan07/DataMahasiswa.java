package pertemuan07;

//No. 7
//Program yang menggunakan kata kunci this
public class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    public void setData(String nama, String npm, String kelas){
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    public void tampilData(){
        System.out.println("\n----- Biodata Mahasiswa -----");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}