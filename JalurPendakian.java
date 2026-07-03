public abstract class JalurPendakian {   // abstract class = tidak bisa langsung di-new

    private String namaJalur;
    private double jarakKm;
    private double estimasiJamDasar;

    public JalurPendakian(String namaJalur, double jarakKm, double estimasiJamDasar) {   // constructor
        this.namaJalur = namaJalur;
        this.jarakKm = jarakKm;
        this.estimasiJamDasar = estimasiJamDasar;
    }

    public String getNamaJalur() {
        return namaJalur;
    }

    public double getJarakKm() {
        return jarakKm;
    }

    public double getEstimasiJamDasar() {
        return estimasiJamDasar;
    }

    public void setNamaJalur(String namaJalur) {
        this.namaJalur = namaJalur;
    }

    public void setJarakKm(double jarakKm) {
        this.jarakKm = jarakKm;
    }

    // method abstract - wajib di-override di class turunan (dasar Polymorphism)
    public abstract double hitungWaktuTempuh(int staminaPendaki);

    public abstract String cekResiko();

    // method biasa, otomatis diwariskan ke semua turunan
    public void tampilkanInfoJalur() {
        System.out.println("Jalur   : " + namaJalur);
        System.out.println("Jarak   : " + jarakKm + " km");
        System.out.println("Resiko  : " + cekResiko());
    }
}