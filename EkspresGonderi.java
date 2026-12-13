public class EkspresGonderi extends Gonderi {
    private boolean ayniGun;
    //süper ile üst sınıftan bilgileri alıp boolean aynı gün ekleyelim
    public EkspresGonderi(
            String takipNo,
            String gonderen,
            String alici,
            double agirlikKg,
            boolean ayniGun
    ) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }
    // teslimatın aynı gün olup olmicanı döndüren metot
    public boolean isAyniGun() {
        return ayniGun;
    }
    // ücretlendirmesi ekspres teslimata göre ek ücretli aynı gün ise
    @Override
    public double ucretHesapla() {
        double ekUcret = ayniGun ? 50.0 : 0.0;
        return 70.0 + agirlikUcreti(12.0) + ekUcret;
    }

    @Override
    public int teslimGunu() {
        return ayniGun ? 0 : 1;
    }
    // türünü yazalım aynı gün olup olmadığını yazalım
    @Override
    public String toString() {
        return super.toString() + " | Tür: Ekspres | Aynı Gün: " + ayniGun;
    }
}