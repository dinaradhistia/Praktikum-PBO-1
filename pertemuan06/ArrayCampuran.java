package pertemuan06;

//No. 10
public class ArrayCampuran {
    public void tampil() {
        Object[] dataCampuran = {19, 0.2, 'C', "Java", true};
        
        System.out.print("[ ");
        for (Object item : dataCampuran) {
            System.out.print(item + " ");
        }
        System.out.print("]");
    }
}