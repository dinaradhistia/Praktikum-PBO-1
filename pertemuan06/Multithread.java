package pertemuan06;

//No. 8
public class Multithread extends Thread {
    private String namaThread;

    public Multithread(String nama) {
        this.namaThread = nama;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(namaThread + " - Eksekusi ke-" + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}