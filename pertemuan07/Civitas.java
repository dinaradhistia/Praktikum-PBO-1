package pertemuan07;

//No. 6
public class Civitas {
    Dosen dosen;
    Mhs mahasiswa;
    Staff staff;

    public Civitas(Dosen dosen, Mhs mahasiswa, Staff staff){
        this.dosen = dosen;
        this.mahasiswa = mahasiswa;
        this.staff = staff;
    }

    public void tampilCivitas(){
        System.out.println("Nama: " + dosen.nama + " | Status: " + dosen.status);
        System.out.println("Nama: " + mahasiswa.nama + " | Status: " + mahasiswa.status);
        System.out.println("Nama: " + staff.nama + " | Status: " + staff.status);
    }
}