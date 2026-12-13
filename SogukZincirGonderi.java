public class SogukZincirGonderi extends Gonderi {
    private int minSicaklik;
    // üst sınıftan gene bilgileri alalım ve kendimiz minSicaklik ekleyelim
    public SogukZincirGonderi(
            String takipNo,
            String gonderen,
            String alici,
            double agirlikKg,
            int minSicaklik
    ) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (minSicaklik < -25 || minSicaklik > 8) {
            throw new IllegalArgumentException(
                    "Minimum sicaklik -25 ile 8 arasinda olmalidir (ikisi de dahil)."
            );
        }
        this.minSicaklik = minSicaklik;
    }
    //getter
    public int getMinSicaklik() {
        return minSicaklik;
    }
    //
    @Override
    public double ucretHesapla() {
        double sicaklikEkUcreti = (minSicaklik < 0) ? 80.0 : 40.0;
        return 60.0 + agirlikUcreti(10.0) + sicaklikEkUcreti;
    }

    @Override
    public int teslimGunu() {
        return 2;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tür: Soğuk Zincir | Min Sıcaklık: " + minSicaklik + " C";
    }
}