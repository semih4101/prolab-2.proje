public class Kfs extends Kara {
    
    private int dayaniklilik;
    private int vurus;


    public static final int DAYANIKLILIK_KFS = 15;
    public static final int VURUS_KFS = 10;  

    public Kfs(){
        super(0);
        this.dayaniklilik = DAYANIKLILIK_KFS;
        this.vurus = VURUS_KFS;
    }
    public Kfs(int seviyePuani){
        super(seviyePuani);
        this.dayaniklilik = DAYANIKLILIK_KFS;
        this.vurus = VURUS_KFS;

    }
    
    public void setSeviyePuani(int seviyePuani){
        this.seviyePuani = seviyePuani;
    }

    @Override
    public int getDayaniklilik(){
        return dayaniklilik;
    }

    @Override
    public int getSeviyePuani(){
        return seviyePuani;
    }

    @Override
    public int getVurus(){
        return vurus;
    }

    @Override
    public String getSinif(){
        return "Kara";
    }

    @Override
    public String getAltsinif(){
        return "KFS";
    }

    

    @Override
    public int getDenizVurusAvantaji(){
        return 10;
    }

    @Override
    public int getHavaVurusAvantaji(){
        return 5;
    }

    @Override
    public void durumGuncelle(int hasar){
        dayaniklilik -= hasar;
        if(dayaniklilik <= 0){
            dayaniklilik = 0;
        }
    }
}
