public class Obüs extends Kara {
    
    private int dayaniklilik;
    private int vurus;

    public static final int DAYANIKLILIK_OBUS = 15;
    public static final int VURUS_OBUS = 10; 
    

    public Obüs(){
        super(0);
        this.dayaniklilik = DAYANIKLILIK_OBUS;
        this.vurus = VURUS_OBUS;
    }

    public Obüs(int seviyePuani){
        super(seviyePuani);
        this.dayaniklilik = DAYANIKLILIK_OBUS;
        this.vurus = VURUS_OBUS;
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
        return "Kara";
    }

    @Override
    public String getAltsinif() {
        return "Obüs";
    }

    @Override
    public int getDenizVurusAvantaji(){
        return 5;
    }

    

    @Override
    public int  getHavaVurusAvantaji() {
        return 0;
    }

    @Override
    public void durumGuncelle(int hasar){
        dayaniklilik -= hasar;
        if (dayaniklilik <= 0) {
            dayaniklilik = 0;
        }
    }
}
