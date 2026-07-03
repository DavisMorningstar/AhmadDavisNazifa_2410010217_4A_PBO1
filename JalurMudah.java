// extends = inheritance, JalurMudah "anak" dari JalurPendakian
public class JalurMudah extends JalurPendakian {

    // constructor anak, langsung lempar data ke constructor induk lewat super()
    public JalurMudah(String namaJalur, double jarakKm, double estimasiJamDasar) {
        super(namaJalur, jarakKm, estimasiJamDasar);
    }

    // @Override = nandain kita ngisi ulang method abstract dari induk
    @Override
    public double hitungWaktuTempuh(int staminaPendaki) {
        // seleksi pakai ternary (?:) - kalau stamina >= 50 faktor 1.0, kalau kurang faktor 1.3 (lebih lama)
        double faktor = staminaPendaki >= 50 ? 1.0 : 1.3;
        return getEstimasiJamDasar() * faktor;
    }

    @Override
    public String cekResiko() {
        return "Rendah";   // jalur mudah = resiko rendah
    }
}