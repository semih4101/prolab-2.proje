public class Firkateyn extends Deniz {
    
    private int dayaniklilik;
    private int vurus;

    public static final int DAYANIKLILIK_FIRKATEYN = 25;
    public static final int VURUS_FIRKATEYN = 10;

    public Firkateyn(){
        super(0);
        this.dayaniklilik = DAYANIKLILIK_FIRKATEYN;
        this.vurus = VURUS_FIRKATEYN;
    }

    public Firkateyn(int seviyePuani){
        super(seviyePuani);
        this.dayaniklilik = DAYANIKLILIK_FIRKATEYN;
        this.vurus = VURUS_FIRKATEYN;
    }

    public void setSeviyePuani(int seviyePuani) {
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
        return "Deniz";
    }

    @Override
    public String getAltsinif(){
        return "Firkateyn";
    }

    @Override
    public int getHavaVurusAvantaji(){
        return 5;
    }

    @Override
    public int getKaraVurusAvantaji(){
        return 0;
    }

    @Override
    public void durumGuncelle(int hasar){
        dayaniklilik -= hasar;
        if(dayaniklilik <= 0 ){
            dayaniklilik = 0;
        }
    }



}
