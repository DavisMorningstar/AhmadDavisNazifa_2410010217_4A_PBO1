public class JalurEkstrem extends JalurPendakian {

    public JalurEkstrem(String namaJalur, double jarakKm, double estimasiJamDasar) {
        super(namaJalur, jarakKm, estimasiJamDasar);
    }

    @Override
    public double hitungWaktuTempuh(int staminaPendaki) {
        double faktor = staminaPendaki >= 75 ? 1.5 : 2.0;
        return getEstimasiJamDasar() * faktor;
    }

    @Override
    public String cekResiko() {
        return "Tinggi";
    }
}