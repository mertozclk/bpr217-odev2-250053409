public abstract class Gonderi {
    //alanlarımızı tanımlıyoruz
    private final String takipNo;
    private String gonderen;
    private String alici;
    private double agirlikKg;
    //Gönder oluşturma yapıcı metot
    protected Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        if (takipNo == null || !takipNo.startsWith("KG") || takipNo.length() != 8) {
            throw new IllegalArgumentException(
                    "Takip numarasi Boş Bıraklamaz!, 'KG' ile Başlamalı ve 8 karakter olmalıdır."
            );
        }
        if (gonderen == null || gonderen.isBlank()) {
            throw new IllegalArgumentException("Gönderen Boş olamaz.");
        }
        if (alici == null || alici.isBlank()) {
            throw new IllegalArgumentException("Alıcı Boş olamaz");
        }
        if (agirlikKg <= 0 || agirlikKg > 50) {
            throw new IllegalArgumentException("Agirlik 0'dan buyuk ve en fazla 50 kg olmalidir.");
        }

        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikKg = agirlikKg;
    }
    //getterlar setter yok!
    public String getTakipNo() {
        return takipNo;
    }

    public String getGonderen() {
        return gonderen;
    }

    public String getAlici() {
        return alici;
    }

    public double getAgirlikKg() {
        return agirlikKg;
    }
    //soyut metotlaraımız
    public abstract double ucretHesapla();
    public abstract int teslimGunu();
    //Alt sınıflar erişsin diye ağırlık ücretini veren metot
    protected double agirlikUcreti(double kgBasinaUcret) {
        return agirlikKg * kgBasinaUcret;
    }
    // indirim varsa indirimi yüzdesiyle birlikte hesaplayıp ücreti döndüren metot
    public double ucretHesapla(double indirimYuzdesi) {
        if (indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException("İndirim yüzdesi 0 ve 50 arasında olmalıdır");
        }
        return ucretHesapla() * (1.0 - (indirimYuzdesi / 100.0));
    }
    // allright
    @Override
    public String toString() {
        return "Takip No: " + takipNo
                + " | Gonderen: " + gonderen
                + " | Alıcı: " + alici
                + " | Ağırlık: " + agirlikKg + " kg";
    }
    // etiketimizi yazdıralım ama çerçeveliymiş gibi olsun bide final olsun ezilmesin
    public final void etiketYazdir() {
        System.out.println("+----------------------------------------+");
        System.out.println("| KARGO GONDERI ETIKETI                  |");
        System.out.println("+----------------------------------------+");
        System.out.println("| Takip No   : " + takipNo);
        System.out.println("| Alici      : " + alici);
        System.out.printf("| Ucret      : %.2f TL%n", ucretHesapla());
        System.out.println("| Teslim Gun : " + teslimGunu() + " gun");
        System.out.println("+----------------------------------------+");
    }
}