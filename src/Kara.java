public abstract class Kara extends SavasAraclari {
    
    //Kara sinifina ait özellikler
    public abstract String getAltsinif(); //Alt sınıf alma
    public abstract int getDenizVurusAvantaji();
    public abstract int getHavaVurusAvantaji();

    //Yapıcı metod
    public Kara(int seviyePuani){
        super(seviyePuani);
    }

    @Override
    public void kartPuaniGoster(){
        super.kartPuaniGoster();
        System.out.println("Alt sinif: " + getAltsinif());
        if(getDenizVurusAvantaji() != 0){
        System.out.println("Deniz Vurus Avantaji: " + getDenizVurusAvantaji());
                                        }
        if(getHavaVurusAvantaji() != 0){                            
        System.out.println("Hava Vurus Avantaji: " + getHavaVurusAvantaji());
                                        }
    }

    @Override
    public abstract void durumGuncelle(int hasar);
    
}
