
public abstract class Hava extends SavasAraclari {
    
    // Hava sınıfına özgü özellikler
    public abstract String getAltsinif(); // Alt sınıf bilgisi
    public abstract int getKaraVurusAvantaji(); // Kara vuruş avantajı
    public abstract int getDenizVurusAvantaji();// sadece siha da var 

    // Yapıcı metod
    public Hava(int seviyePuani) {
        super(seviyePuani); 
    }

    
    @Override
    public void kartPuaniGoster() {
        super.kartPuaniGoster(); // Üst sınıf metodunu çağır
        System.out.println("Alt sinif: " + getAltsinif());
       if(getKaraVurusAvantaji() != 0){
        System.out.println("Kara Vurus Avantaji: " + (getKaraVurusAvantaji()));
                                        }
        if(getDenizVurusAvantaji() != 0){
        System.out.println("Deniz Vurus Avantaji: " + (getDenizVurusAvantaji()));
                    }
    }

    
    @Override
    public abstract void durumGuncelle(int hasar);

    public void setseviyePuani(int seviyePuani){
        this.seviyePuani = seviyePuani;
    }
}

