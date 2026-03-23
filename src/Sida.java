public class Sida extends Deniz {

    private int dayaniklilik;
    private int vurus;

    public static final int DAYANIKLILIK_SIDA = 15;
    public static final int VURUS_SIDA = 10 ;

    public Sida(){
        super(0);
        this.dayaniklilik = DAYANIKLILIK_SIDA;
        this.vurus = VURUS_SIDA;
    }

    public Sida(int seviyePuani){
        super(seviyePuani);
        this.dayaniklilik = DAYANIKLILIK_SIDA;
        this.vurus = VURUS_SIDA;

    }

    public void setSeviyePuani(int seviyePuani){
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
        return "Deniz";  
    }

    @Override
    public String getAltsinif() {
        return "Sida"; 
    }

    @Override
    public int getHavaVurusAvantaji() {
        return 10; 
    }

    @Override
    public int getKaraVurusAvantaji(){
        return 10; 
    }

    @Override
    public void durumGuncelle(int hasar){
        dayaniklilik -= hasar;
        if (dayaniklilik <= 0){
            dayaniklilik = 0;
        }
    }

}
