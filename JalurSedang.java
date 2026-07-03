public class JalurSedang extends JalurPendakian {

    public JalurSedang(String namaJalur, double jarakKm, double estimasiJamDasar) {
        super(namaJalur, jarakKm, estimasiJamDasar);
    }

    @Override
    public double hitungWaktuTempuh(int staminaPendaki) {
        // ambang batas stamina lebih tinggi (60) dibanding JalurMudah, soalnya lebih berat
        double faktor = staminaPendaki >= 60 ? 1.2 : 1.6;
        return getEstimasiJamDasar() * faktor;
    }

    @Override
    public String cekResiko() {
        return "Sedang";
    }
}