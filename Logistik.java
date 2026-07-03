public class Logistik {

    private double airLiter;       // atribut sisa air
    private int porsiMakanan;      // atribut sisa makanan

    public Logistik(double airLiter, int porsiMakanan) {   // constructor
        this.airLiter = airLiter;
        this.porsiMakanan = porsiMakanan;
    }

    public double getAirLiter() {              // getter
        return airLiter;
    }

    public int getPorsiMakanan() {             // getter
        return porsiMakanan;
    }

    public void setAirLiter(double airLiter) {           // setter/mutator
        this.airLiter = airLiter;
    }

    public void setPorsiMakanan(int porsiMakanan) {      // setter/mutator
        this.porsiMakanan = porsiMakanan;
    }

    // dipanggil tiap lewat pos, mengurangi logistik
    public void gunakanLogistik(double air, int makanan) throws LogistikHabisException {
        this.airLiter -= air;
        this.porsiMakanan -= makanan;

        if (this.airLiter <= 0 || this.porsiMakanan <= 0) {   // kalau abis, lempar error
            throw new LogistikHabisException("Logistik habis! Sisa air: "
                    + Math.max(this.airLiter, 0) + "L, sisa makanan: "
                    + Math.max(this.porsiMakanan, 0) + " porsi.");
        }
    }
}