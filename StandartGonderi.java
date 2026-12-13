public class StandartGonderi extends Gonderi {
    //super ile üst sınıfın yapıcısını çağıralıms
    public StandartGonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        super(takipNo, gonderen, alici, agirlikKg);
    }
    //allright ile ezelim ücret 40+ ağırlık * 8
    @Override
    public double ucretHesapla() {
        return 40.0 + agirlikUcreti(8.0);
    }
    //Standart gönderide teslim günü 3 günmüş
    @Override
    public int teslimGunu() {
        return 3;
    }
    //türümüz standart
    @Override
    public String toString() {
        return super.toString() + " | Tür: Standart";
    }
}