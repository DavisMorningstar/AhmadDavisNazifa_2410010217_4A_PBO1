public class Pendaki {

    private String nama;               // atribut nama pendaki
    private int stamina;               // atribut stamina, range 0-100
    private String[] perlengkapan;     // array — nyimpen banyak perlengkapan sekaligus

    // constructor: isi nama, stamina awal, dan daftar perlengkapan
    public Pendaki(String nama, int stamina, String[] perlengkapan) {
        this.nama = nama;
        this.stamina = stamina;
        this.perlengkapan = perlengkapan;
    }

    public String getNama() {              // getter nama
        return nama;
    }

    public int getStamina() {              // getter stamina
        return stamina;
    }

    public String[] getPerlengkapan() {    // getter array perlengkapan
        return perlengkapan;
    }

    public void setStamina(int stamina) {  // setter, buat ubah stamina manual kalau perlu
        this.stamina = stamina;
    }

    // method ini dipanggil tiap lewat pos, buat ngurangin stamina
    public void kurangiStamina(int jumlah) throws StaminaHabisException {
        this.stamina -= jumlah;                // kurangi stamina sesuai jumlah
        if (this.stamina <= 0) {               // kalau stamina abis/minus
            this.stamina = 0;                  // jangan sampai nilai minus, dipatok ke 0
            throw new StaminaHabisException(nama + " kehabisan stamina di tengah perjalanan!");
        }
    }

    // method buat nampilin isi array perlengkapan satu-satu
    public void tampilkanPerlengkapan() {
        System.out.print("Perlengkapan: ");
        for (int i = 0; i < perlengkapan.length; i++) {    // perulangan - looping tiap index array
            System.out.print(perlengkapan[i]);             // cetak nama perlengkapan ke-i
            if (i != perlengkapan.length - 1) System.out.print(", ");  // kasih koma kecuali item terakhir
        }
        System.out.println();
    }
}