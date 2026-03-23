// Soyut Sınıf
public abstract class SavasAraclari {
    

    protected int seviyePuani;
    protected int dayaniklilik;

    public SavasAraclari(int seviyePuani) {
        this.seviyePuani = seviyePuani;
    }

    // Seviye puanı ayarlama metodu
    public void setSeviyePuani(int seviyePuani) {
        this.seviyePuani = seviyePuani;
    }

    // Seviye puanını alma metodu
    public int getSeviyePuani() {
        return seviyePuani;
    }

    public abstract int getDayaniklilik();
    public abstract int getVurus();
    public abstract String getSinif();
    public abstract void durumGuncelle(int hasar);
    public abstract String getAltsinif(); // Alt sınıf bilgisi için soyut metod


    // Kart puanını göstermek için metot
    public void kartPuaniGoster() {
        System.out.println("Seviye Puani: " + seviyePuani);
        System.out.println("Dayaniklilik: " + getDayaniklilik());
        System.out.println("Vurus: " + getVurus());
    }
}

