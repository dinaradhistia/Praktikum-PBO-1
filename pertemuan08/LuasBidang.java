package pertemuan08;

//No. 5
//Menentukan luas bidang
public class LuasBidang {
    //Bidang utuh:
    // - panjang = 10
    // - lebar = 5
    
    //Bidang putih:
    // - panjang = 8
    // - lebar = 4
    
    int panjang, lebar;

    public LuasBidang(int panjang, int lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public int hitungLuas(){
        return panjang * lebar;
    }

    public int hitungBidangHitam(LuasBidang dalam){
        return this.hitungLuas() - dalam.hitungLuas();
    }
}