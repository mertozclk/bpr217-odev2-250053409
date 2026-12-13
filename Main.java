public class Main {
    public static void main(String[] args) {
        //başlık
        String ogr_isim="Mert Özçelik";
        String ogr_numara="250053409";
        System.out.println("BPR217 Ödev 2 |"+ogr_isim+ "|"+ ogr_numara);
        // her türden en az 2 tane gönderi oluşturalım
        Gonderi[] gonderiler = {
                new StandartGonderi("KG100001", "Mert Ozcelik", "Yasar Güngordu", 3.0),
                new StandartGonderi("KG100002", "Dilan Kelleci", "Mert Ozcelik", 1.5),
                new EkspresGonderi("KG100003", "Ramazan Turkeli", "Eray Gogebakan", 2.0, true),
                new EkspresGonderi("KG100004", "Okan Buruk", "Ismet Inonu", 4.0, false),
                new SogukZincirGonderi("KG100005", "Sherlock Holmes", "Memed Abi", 5.0, -18),
                new SogukZincirGonderi("KG100006", "Alaiye Kasap", "N.A.S.A", 2.5, 4),
                new UluslararasiGonderi("KG100007", "Mert Ozcelik", "Jan Kowalski", 3.5, "Polonya", 220.0),
                new UluslararasiGonderi("KG100008", "Alanya Ihracat", "Lukas Weber", 2.0, "Almanya", 0.0)
        };

        // ne kadar gönderi varsa o kadar etiket yazdıralım
        for (int i = 0; i < gonderiler.length; i++) {
            gonderiler[i].etiketYazdir();
        }

        // Toplam Ciro en pahalı gönderinin ücreti ve takip no su ve toplam teslim günü
        double toplamCiro = 0.0;
        double enPahaliUcret = gonderiler[0].ucretHesapla();
        String enPahaliTakipNo = gonderiler[0].getTakipNo();
        int toplamTeslimGunu = 0;

        for (int i = 0; i < gonderiler.length; i++) {
            double ucret = gonderiler[i].ucretHesapla();
            toplamCiro += ucret;
            toplamTeslimGunu += gonderiler[i].teslimGunu();

            if (ucret > enPahaliUcret) {
                enPahaliUcret = ucret;
                enPahaliTakipNo = gonderiler[i].getTakipNo();
            }
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;

        System.out.printf("Toplam Ciro: %.2f TL%n", toplamCiro);
        System.out.println("En Pahali Gonderi Takip No: " + enPahaliTakipNo);
        System.out.printf("Ortalama Teslim Gunu: %.2f%n", ortalamaTeslimGunu);

        // ekspres gönderileri sayma
        int ayniGunEkspresSayisi = 0;
        for (int i = 0; i < gonderiler.length; i++) {
            if (gonderiler[i] instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderiler[i];
                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("Ayni Gun Teslim Edilecek Ekspres Gonderi Sayisi: " + ayniGunEkspresSayisi);

        // yüzde 15 indirimli ücretleri hesapla
        double indirimliUcret = gonderiler[0].ucretHesapla(15);
        System.out.printf("%s icin %%15 indirimli ucret: %.2f TL%n", gonderiler[0].getTakipNo(), indirimliUcret);

        // soyut sınıftan doğrudan nesne oluşturmaya çalışmak derleme hatası alıcaz.
        //Gonderi hataliGonderi = new Gonderi("KG000001", "Ali Kaya", "Ayşe Demir", 2.0);
    }
}