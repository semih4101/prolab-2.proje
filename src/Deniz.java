public abstract class Deniz extends SavasAraclari {
    
    //Deniz sınıfına ait özellikler
    public abstract String getAltsinif();
    public abstract int getHavaVurusAvantaji();
    public abstract int getKaraVurusAvantaji();

    //Constructor metod
    public Deniz(int seviyePuani){
        super(seviyePuani);
    }
    
    @Override
    public void kartPuaniGoster(){
        super.kartPuaniGoster();
        System.out.println("Alt sinif: " + getAltsinif());
        if(getHavaVurusAvantaji() != 0){
            System.out.println("Hava Vurus Avantaji: " + getHavaVurusAvantaji());
        }
        if(getKaraVurusAvantaji() != 0 ){
            System.out.println("Kara Vurus Avantaji: " + getKaraVurusAvantaji());
        }
    }

    @Override
    public abstract void durumGuncelle(int hasar);
}
