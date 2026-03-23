public class Ucak extends Hava {
   
    private int dayaniklilik;
    private int vurus;

    public static final int DAYANIKLILIK_UCAK = 15;
    public static final int VURUS_UCAK = 10;  
    
    public Ucak(int seviyePuani) {
        super(seviyePuani); 
        this.dayaniklilik = DAYANIKLILIK_UCAK;
        this.vurus = VURUS_UCAK;
    }

    public Ucak() {
        super(0); 
        this.dayaniklilik = DAYANIKLILIK_UCAK;
        this.vurus = VURUS_UCAK;
    }

    public void setSeviyePuani(int seviyePuani) {
        this.seviyePuani = seviyePuani;
    }

    @Override
    public int getDayaniklilik() {
        return dayaniklilik; 
    }
    
    @Override
    public int getSeviyePuani(){
        return seviyePuani;
    }

    @Override
    public int getVurus() {
        return vurus; 
    }

    @Override
    public String getSinif() {
        return "Hava"; // 
    }

    @Override
    public String getAltsinif() {
        return "Ucak"; // Alt sınıf bilgisi
    }
    
    @Override
    public int getDenizVurusAvantaji(){
        return 0; 
    }

    @Override
    public int getKaraVurusAvantaji() {
        return 10; // Uçakların kara vuruş avantajı var
    }

    @Override
    public void durumGuncelle(int hasar) {
        dayaniklilik -= hasar; // Hasar aldığında dayanıklılığı güncelle
        if (dayaniklilik < 0) {
            dayaniklilik = 0; 
        }
    }

    
}
