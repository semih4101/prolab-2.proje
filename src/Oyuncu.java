import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class Oyuncu { 
    private int oyuncuID;
    private String oyuncuAdi;
    private int skor;
    private List<SavasAraclari> eldekiKartlar;
    private List<SavasAraclari> secilenKartlar;
    private List<SavasAraclari> kullanilanKartlar;

    public Oyuncu() {
        this.oyuncuID = 0;
        this.oyuncuAdi = "Bilgisayar";
        this.skor = 0;
        this.eldekiKartlar = new ArrayList<>();
        this.secilenKartlar = new ArrayList<>();
        this.kullanilanKartlar = new ArrayList<>();
    }

    public Oyuncu(int oyuncuID, String oyuncuAdi, int skor) {
        this.oyuncuID = oyuncuID;
        this.oyuncuAdi = oyuncuAdi;
        this.skor = skor;
        this.eldekiKartlar = new ArrayList<>();
        this.secilenKartlar = new ArrayList<>();
        this.kullanilanKartlar = new ArrayList<>();
    }

    /*public void kartSec() {
        secilenKartlar.clear(); // Yeni seçim için secilenKartlar'ı temizle

        if (oyuncuAdi.equalsIgnoreCase("Bilgisayar")) {
            Random random = new Random();
            while (secilenKartlar.size() < 3) {
                // Eğer tüm kartlar kullanıldıysa, kullanilanKartlar listesini sıfırla
                if (kullanilanKartlar.size() == eldekiKartlar.size()) {
                    kullanilanKartlar.clear(); // Bu durum tüm kartlar bir turda kullanıldıysa gerçekleşir
                }

                int index = random.nextInt(eldekiKartlar.size());
                SavasAraclari secilenKart = eldekiKartlar.get(index);

                if (!kullanilanKartlar.contains(secilenKart)) {
                    secilenKartlar.add(secilenKart);
                    kullanilanKartlar.add(secilenKart); // Seçilen kartı kullanılmışlara ekle
                }
            }
        } else {
            // Oyuncu için manuel seçim
            Scanner scanner = new Scanner(System.in);
            System.out.println("Elinizdeki kartlardan 3 tanesini seçin (1 - " + (eldekiKartlar.size()) + "):");

            while (secilenKartlar.size() < 3) {
                // Eğer tüm kartlar kullanıldıysa kullanilanKartlar listesini sıfırla
                if (kullanilanKartlar.size() == eldekiKartlar.size()) {
                    kullanilanKartlar.clear(); // Tüm kartlar bir kez kullanıldıysa, sıfırla
                }

                // Elde olan kartları göster
                for (int i = 0; i < eldekiKartlar.size(); i++) {
                    System.out.println((i + 1) + ": " + eldekiKartlar.get(i).getAltsinif());
                }

                System.out.print("Bir kart seçin: ");
                int secim = scanner.nextInt() - 1;

                // Geçerli bir seçim yapıldığında karta ekle
                if (secim >= 0 && secim < eldekiKartlar.size()) {
                    SavasAraclari secilenKart = eldekiKartlar.get(secim);
                    if (!kullanilanKartlar.contains(secilenKart)) {
                        secilenKartlar.add(secilenKart);
                        kullanilanKartlar.add(secilenKart); // Seçilen kartı kullanılmışlara ekle
                    } else {
                        System.out.println("Bu kart daha önce seçildi. Başka bir kart seçin.");
                    }
                } else {
                    System.out.println("Geçersiz seçim. Lütfen geçerli bir kart numarası girin.");
                }
            }
        }
    }*/
    public void kartSec() {
        secilenKartlar.clear(); // Yeni seçim için secilenKartlar'ı temizle

        if (oyuncuAdi.equalsIgnoreCase("Bilgisayar")) {
            Random random = new Random();
            while (secilenKartlar.size() < 3) {
                // Eğer tüm kartlar kullanıldıysa, kullanilanKartlar listesini sıfırla
                if (kullanilanKartlar.size() == eldekiKartlar.size()) {
                    kullanilanKartlar.clear(); // Bu durum tüm kartlar bir turda kullanıldıysa gerçekleşir
                }

                int index = random.nextInt(eldekiKartlar.size());
                SavasAraclari secilenKart = eldekiKartlar.get(index);

                if (!kullanilanKartlar.contains(secilenKart)) {
                    secilenKartlar.add(secilenKart);
                    kullanilanKartlar.add(secilenKart); // Seçilen kartı kullanılmışlara ekle
                }
            }
        } else {
            // Oyuncu için manuel seçim
            Scanner scanner = new Scanner(System.in);
            System.out.println("Elinizdeki kartlardan 3 tanesini seçin (1 - " + (eldekiKartlar.size()) + "):");

            while (secilenKartlar.size() < 3) {
                // Eğer tüm kartlar kullanıldıysa kullanilanKartlar listesini sıfırla
                if (kullanilanKartlar.size() == eldekiKartlar.size()) {
                    kullanilanKartlar.clear(); // Tüm kartlar bir kez kullanıldıysa, sıfırla
                }

                // Elde olan kartları göster
                for (int i = 0; i < eldekiKartlar.size(); i++) {
                    System.out.println((i + 1) + ": " + eldekiKartlar.get(i).getAltsinif());
                }

                System.out.print("Bir kart seçin: ");
                int secim = scanner.nextInt() - 1;

                // Geçerli bir seçim yapıldığında karta ekle
                if (secim >= 0 && secim < eldekiKartlar.size()) {
                    SavasAraclari secilenKart = eldekiKartlar.get(secim);
                    if (!kullanilanKartlar.contains(secilenKart)) {
                        secilenKartlar.add(secilenKart);
                        kullanilanKartlar.add(secilenKart); // Seçilen kartı kullanılmışlara ekle
                    } else {
                        System.out.println("Bu kart daha önce seçildi. Başka bir kart seçin.");
                    }
                } else {
                    System.out.println("Geçersiz seçim. Lütfen geçerli bir kart numarası girin.");
                }
            }
        }
    }



    public List<SavasAraclari> getKullanilanKartlar() {
        return kullanilanKartlar;
    }

    public void setKullanilanKartlar(List<SavasAraclari> kullanilanKartlar) {
        this.kullanilanKartlar = kullanilanKartlar;
    }

    public void eldekiKartlariGuncelle() {
        eldekiKartlar.removeIf(kart -> kart.getDayaniklilik() <= 0);
    }

    public void kartEkleSeviyeVeSkor(SavasAraclari kaybedenKart, SavasAraclari kazananKart) {
        int seviyeArtisi = Math.max(kaybedenKart.getSeviyePuani(), 10);
        kazananKart.setSeviyePuani(kazananKart.getSeviyePuani() + seviyeArtisi);
        this.skor += seviyeArtisi;
    }

    public void kartEkle(SavasAraclari kart) {
        eldekiKartlar.add(kart);
    }

    public int getSkor() {
        return skor;
    }

    public void setSkor(int skor) {
        this.skor = skor;
    }

    public List<SavasAraclari> getSecilenKartlar() {
        return secilenKartlar;
    }

    public List<SavasAraclari> getEldekiKartlar() {
        return eldekiKartlar;
    }

    // Skoru ve oyuncu adını göstermek için puanGoster metodu
    /*public void puanGoster() {
        System.out.println(oyuncuAdi + " Skor: " + skor);
    }*/

    public int toplamDayaniklilik() {
        int toplam = 0;
        for (SavasAraclari kart : eldekiKartlar) {
            toplam += kart.getDayaniklilik();
        }
        return toplam;
    }
}
