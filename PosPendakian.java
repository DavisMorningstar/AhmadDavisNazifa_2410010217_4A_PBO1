public class PosPendakian {

    private String namaPos;        // atribut nama pos, private = encapsulation
    private int ketinggianMdpl;    // atribut ketinggian pos (meter di atas permukaan laut)

    // constructor: dipanggil pas bikin object baru, buat isi data awal
    public PosPendakian(String namaPos, int ketinggianMdpl) {
        this.namaPos = namaPos;              // "this.namaPos" = punya class, "namaPos" = parameter
        this.ketinggianMdpl = ketinggianMdpl;
    }

    // accessor / getter: cara ngambil nilai namaPos dari luar class
    public String getNamaPos() {
        return namaPos;
    }

    // accessor / getter: cara ngambil nilai ketinggianMdpl dari luar class
    public int getKetinggianMdpl() {
        return ketinggianMdpl;
    }
}