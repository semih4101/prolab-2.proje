public class Siha extends Hava {
    
    private int dayaniklilik;
    private int vurus;

    public static final int DAYANIKLILIK_SIHA = 15;
    public static final int VURUS_SIHA = 10;  


    public Siha(){
        super(0);
        this.dayaniklilik = DAYANIKLILIK_SIHA; 
        this.vurus = VURUS_SIHA;
    }

    public Siha(int seviyePuani){
        super(seviyePuani);
        this.dayaniklilik = DAYANIKLILIK_SIHA; 
        this.vurus = VURUS_SIHA;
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
        return "Hava";  
    }

    @Override
    public String getAltsinif() {
        return "Siha"; 
    }

    @Override
    public int getKaraVurusAvantaji() {
        return 10; 
    }

    @Override
    public int getDenizVurusAvantaji(){
        return 10; 
    }

    @Override
    public void durumGuncelle(int hasar){
        dayaniklilik -= hasar;
        if (dayaniklilik <= 0 ){
            dayaniklilik = 0;
        }

    }

}

