import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Oyun extends Application {

    private static final int maksimumhamle = 5; // Toplam hamle sayısı
    public static String oyuncuAdi;
    public static int oyuncuID;

    private static Oyuncu kullanici; // Kullanıcı bilgilerini tutan nesne
    private Stage primaryStage; // Ana pencere

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        girisekrani(); // İlk olarak giriş ekranını göster
    }

    private void girisekrani() {
        // Arka plan resmi yolu
        String arkaPlanResmiYolu = "file:C:/Users/Semih/Desktop/javagrafik deneme5/javagrafik deneme5/resimler/oyunekranı.jpg";
        Image arkaPlanResmi = new Image(arkaPlanResmiYolu);

        // Arka plan resmi ile VBox oluştur
        BackgroundImage backgroundImage = new BackgroundImage(
                arkaPlanResmi,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                BackgroundSize.DEFAULT
        );

        VBox vbox = new VBox(20);
        vbox.setStyle("-fx-padding: 20;");
        vbox.setAlignment(Pos.CENTER); // Ortala
        Background background = new Background(backgroundImage);
        vbox.setBackground(background);

        // Kullanıcı adı ve ID için label ve metin kutuları
        Label nameLabel = new Label("Kullanıcı Adı:");
        nameLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");
        TextField nameField = new TextField();

        Label idLabel = new Label("Kullanıcı ID:");
        idLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");
        TextField idField = new TextField();

        // Devam et butonu
        Button submitButton = new Button("Devam Et");
        submitButton.setStyle("-fx-font-size: 14px; "
                + "-fx-font-weight: bold; "
                + "-fx-background-color: #4CAF50; "
                + "-fx-text-fill: white; "
                + "-fx-padding: 10px 20px; "
                + "-fx-border-radius: 5px;");

        submitButton.setOnAction(e -> {
            try {
                oyuncuAdi = nameField.getText();
                oyuncuID = Integer.parseInt(idField.getText());

                if (oyuncuAdi.isEmpty() || oyuncuID < 0) {
                    throw new Exception("Geçerli bir kullanıcı adı ve ID giriniz.");
                }

                kullanici = new Oyuncu(oyuncuID, oyuncuAdi, 0); // Oyuncu nesnesini oluştur
                oyunmodusecimi();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Hata");
                alert.setHeaderText("Giriş Hatası");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        vbox.getChildren().addAll(nameLabel, nameField, idLabel, idField, submitButton);

        // Sahneyi ayarla
        Scene loginScene = new Scene(vbox, 800, 600);
        primaryStage.setScene(loginScene);
        primaryStage.setTitle("Kullanıcı Girişi");
        primaryStage.setFullScreen(false);
        primaryStage.show();
    }


    private void oyunmodusecimi() {
        // Arka plan resmi yolu
        String arkaPlanResmiYolu = "file:C:/Users/Semih/Desktop/javagrafik deneme5/javagrafik deneme5/resimler/oyunekranı.jpg"; // Arka plan resminizin yolu
        Image arkaPlanResmi = new Image(arkaPlanResmiYolu); // Resmi yükle

        // Arka plan resmi ile background image oluştur
        BackgroundImage backgroundImage = new BackgroundImage(
            arkaPlanResmi,
            BackgroundRepeat.NO_REPEAT, // Arka planı tekrar etme
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.CENTER,  // Resmi ortala
            BackgroundSize.DEFAULT       // Boyutu otomatik tut
        );

        // VBox oluştur ve arka planı ekle
        VBox vbox = new VBox(20); // 20px aralık ile elemanları yerleştir
        vbox.setStyle("-fx-padding: 20; -fx-alignment: top_left;"); // VBox'u sola hizalayacak şekilde ayarla

        Background background = new Background(backgroundImage); // Arka planı ayarla
        vbox.setBackground(background); // VBox'a arka planı ekle

        //  yazısını siyah bar içinde beyaz metinle tıklanamaz buton yapma
        Button secimLabelButon = new Button("Oyun Modu Seçimi");
        secimLabelButon.setStyle("-fx-font-size: 18px; "
                + "-fx-font-weight: bold; "
                + "-fx-text-fill: #FFFFFF; "  // Beyaz metin
                + "-fx-background-color: #212121; "  // Daha koyu bir gri
                + "-fx-opacity: 1.0;"  // Tam opaklık, şeffaflık yok
                + "-fx-padding: 20px 40px; "
                + "-fx-border-radius: 10px;");  // Butona yuvarlak köşeler

        secimLabelButon.setDisable(true);  // Butonu tıklanamaz yapar


        // Butonları oluştur
        Button konsolButton = new Button("Konsolda Oyna");
        Button grafikButton = new Button("Grafik Arayüzde Oyna");

        // Konsol butonuna stil verme
        konsolButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px;");
        konsolButton.setOnMouseEntered(e -> konsolButton.setStyle("-fx-background-color: #45a049; -fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px;"));
        konsolButton.setOnMouseExited(e -> konsolButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px;"));

        // Grafik butonuna stil verme
        grafikButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #2196F3; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px;");
        grafikButton.setOnMouseEntered(e -> grafikButton.setStyle("-fx-background-color: #1976D2; -fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px;"));
        grafikButton.setOnMouseExited(e -> grafikButton.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: #2196F3; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px;"));

        // Butonların tıklanma eylemleri
        konsolButton.setOnAction(e -> {
            primaryStage.close();
            konsoloyunuekrani(); // Konsol oyununu başlat
        });

        grafikButton.setOnAction(e -> grafikoyunuekrani()); // Grafik arayüze geçiş yap

        // VBox ve HBox ile elemanları hizalama
        HBox hbox = new HBox(20); // Yatayda aralık
        hbox.setAlignment(Pos.CENTER_LEFT); // Yatayda sola hizalama

        // VBox'a elemanları ekle
        vbox.getChildren().addAll(secimLabelButon, hbox);

        // HBox'a butonları ekle
        hbox.getChildren().addAll(konsolButton, grafikButton);

        // Sol orta hizalama
        vbox.setAlignment(Pos.CENTER); // Dikeyde ortalama

        // Yeni sahneyi oluştur ve sahnenin boyutlarını resmin boyutlarına ayarla
        Scene secimScene = new Scene(vbox,800,600); // Ekranın boyutlarını resmin boyutlarına ayarla
        primaryStage.setScene(secimScene);
        primaryStage.setTitle("Oyun Modu Seçimi");
        primaryStage.setFullScreen(false); // Tam ekran yapmaz
        primaryStage.show();
    }



    private void grafikoyunuekrani() {
        // OyunFX'in grafikleri burada başlatılır
        OyunFX oyunFX = new OyunFX(); // OyunFX nesnesini çağır
        try {
            oyunFX.start(primaryStage); // Mevcut primaryStage'de başlat
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void konsoloyunuekrani(){
        Scanner scanner = new Scanner(System.in);

        // Oyuncuları oluşturma
        Oyuncu bilgisayar = new Oyuncu();

        // Kartları dağıt
        kartlariDagit(bilgisayar, bilgisayar.getSkor());
        kartlariDagit(kullanici, kullanici.getSkor());

        // Oyun başlasın
        Oyun oyun = new Oyun();
        int hamleSayisi = 0; // Hamle sayısını takip et

        while (hamleSayisi < maksimumhamle && kullanici.getEldekiKartlar().size() > 1 && bilgisayar.getEldekiKartlar().size() > 1) {
            kullanici.kartSec();
            bilgisayar.kartSec();

            // Saldırı hesaplaması
            oyun.SaldiriHesapla(kullanici, bilgisayar);

            // Hamle sonrası her iki oyuncuya birer kart ekle
            kullanici.kartEkle(rastgeleKartVer(kullanici.getSkor()));
            bilgisayar.kartEkle(rastgeleKartVer(bilgisayar.getSkor()));

            // Hamle sonu durumunu yazdır
            oyun.dosyayayazdir(hamleSayisi + 1, kullanici, bilgisayar);

            hamleSayisi++; // Hamle sayısını artır

            // Hamle sonrasında herhangi bir oyuncunun kart sayısı 1'e düştü mü kontrol et
            if (kullanici.getEldekiKartlar().size() == 1 || bilgisayar.getEldekiKartlar().size() == 1) {
                // Elinde yalnızca 1 kartı kalan oyuncuya 2 yeni kart ver ve oyunu sona erdir
                if (kullanici.getEldekiKartlar().size() == 1) {
                    kullanici.kartEkle(rastgeleKartVer(kullanici.getSkor()));
                    kullanici.kartEkle(rastgeleKartVer(kullanici.getSkor()));
                } else if (bilgisayar.getEldekiKartlar().size() == 1) {
                    bilgisayar.kartEkle(rastgeleKartVer(bilgisayar.getSkor()));
                    bilgisayar.kartEkle(rastgeleKartVer(bilgisayar.getSkor()));
                }
                break; // Bu hamleden sonra oyun sona erer
            }
        }

        kazanankisi(kullanici, bilgisayar);
        scanner.close();

    }


public void dosyayayazdir(int turNumarasi, Oyuncu kullanici, Oyuncu bilgisayar) {
    String dosyaYolu = "C:\\Users\\Semih\\Desktop\\java final\\turSonuDurum.txt";

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(dosyaYolu, true))) {
        writer.write("Tur: " + turNumarasi + "\n");

        writer.write("Kullanıcının Seçtiği Kartlar:\n");
        for (int i = 0; i < kullanici.getSecilenKartlar().size(); i++) {
            SavasAraclari kart = kullanici.getSecilenKartlar().get(i);
            SavasAraclari rakipKart = bilgisayar.getSecilenKartlar().get(i);

            String kartAdi = kart.getAltsinif();
            int toplamSaldiri = saldirimiktarihesaplama(kart, rakipKart); // Ekstra saldırı avantajlarını ekliyoruz
            writer.write(" - " + kartAdi +  " | Dayanıklılık: " + kart.getDayaniklilik() +
                         ", Vuruş: " + kart.getVurus() + ", Ekstra Saldırı: " + toplamSaldiri + "\n");
        }

        writer.write("Bilgisayarın Seçtiği Kartlar:\n");
        Map<String, Integer> bilgisayarKartNumaralari = new HashMap<>();
        for (int i = 0; i < bilgisayar.getSecilenKartlar().size(); i++) {
            SavasAraclari kart = bilgisayar.getSecilenKartlar().get(i);
            SavasAraclari rakipKart = kullanici.getSecilenKartlar().get(i);

            String kartAdi = kart.getAltsinif();
            int toplamSaldiri = saldirimiktarihesaplama(kart, rakipKart); // Ekstra saldırı avantajlarını ekliyoruz
            writer.write(" - " + kartAdi + " | Dayanıklılık: " + kart.getDayaniklilik() +
                         ", Vuruş: " + kart.getVurus() + ", Ekstra Saldırı: " + toplamSaldiri + "\n");
        }

        writer.write("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor() + "\n");
        writer.write("---------------------------------------------------\n");

    } catch (IOException e) {
        System.out.println("Dosyaya yazarken bir hata oluştu: " + e.getMessage());
    }
}

    public static void kazanankisi(Oyuncu kullanici, Oyuncu bilgisayar) {
        // 1. Kartların tükenmesi durumu kontrolü
        if (kullanici.getEldekiKartlar().isEmpty()) {
            System.out.println("Bilgisayar tüm kartları eledi ve oyunu kazandı!");
            System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
            return;
        } else if (bilgisayar.getEldekiKartlar().isEmpty()) {
            System.out.println("Kullanıcı tüm kartları eledi ve oyunu kazandı!");
            System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
            return;
        }

        // 2. Hamle sayısı dolduğunda skora göre kazanma kontrolü
        if (kullanici.getSkor() > bilgisayar.getSkor()) {
            System.out.println("Kullanıcı skoru daha yüksek, oyunu kazandı!");
            System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
        } else if (bilgisayar.getSkor() > kullanici.getSkor()) {
            System.out.println("Bilgisayar skoru daha yüksek, oyunu kazandı!");
            System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
        } else {
            // 3. Skor eşitse dayanıklılık toplamlarına göre kazananı belirle
            int kullaniciDayaniklilikToplami = kullanici.toplamDayaniklilik();
            int bilgisayarDayaniklilikToplami = bilgisayar.toplamDayaniklilik();

            if (kullaniciDayaniklilikToplami > bilgisayarDayaniklilikToplami) {
                int fark = kullaniciDayaniklilikToplami - bilgisayarDayaniklilikToplami;
                kullanici.setSkor(kullanici.getSkor() + fark);
                System.out.println("Kullanıcı dayanıklılık değeriyle kazandı ve skora " + fark + " puan eklendi!");
                System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
            } else if (bilgisayarDayaniklilikToplami > kullaniciDayaniklilikToplami) {
                int fark = bilgisayarDayaniklilikToplami - kullaniciDayaniklilikToplami;
                bilgisayar.setSkor(bilgisayar.getSkor() + fark);
                System.out.println("Bilgisayar dayanıklılık değeriyle kazandı ve skora " + fark + " puan eklendi!");
                System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
            } else {
                System.out.println("Oyun berabere!");
                System.out.println("Kullanıcı Skoru: " + kullanici.getSkor() + ", Bilgisayar Skoru: " + bilgisayar.getSkor());
            }
        }
    }

    public static SavasAraclari rastgeleKartVer(int skor) {
        Random random = new Random();
        int randomsayi = skor < 20 ? random.nextInt(3) : random.nextInt(6);

        switch (randomsayi) {
            case 0: return new Ucak();
            case 1: return new Obüs();
            case 2: return new Firkateyn();
            case 3: return new Siha();
            case 4: return new Sida();
            case 5: return new Kfs();
            default: throw new IllegalArgumentException("kullanilamayan deger: " + randomsayi);
        }
    }

    public static void kartlariDagit(Oyuncu oyuncu, int skor) {
        Random random = new Random();
        while (oyuncu.getEldekiKartlar().size() < 6) {
            int randomsayi2 = skor < 20 ? random.nextInt(3) : random.nextInt(6);

            switch (randomsayi2) {
                case 0: oyuncu.kartEkle(new Ucak()); break;
                case 1: oyuncu.kartEkle(new Obüs()); break;
                case 2: oyuncu.kartEkle(new Firkateyn()); break;
                case 3: oyuncu.kartEkle(new Siha()); break;
                case 4: oyuncu.kartEkle(new Sida()); break;
                case 5: oyuncu.kartEkle(new Kfs()); break;
            }
        }
    }

    public void SaldiriHesapla(Oyuncu oyuncu, Oyuncu bilgisayar) {
        List<SavasAraclari> oyuncuKartlar = oyuncu.getSecilenKartlar();
            List<SavasAraclari> bilgisayarKartlar = bilgisayar.getSecilenKartlar();

        for (int i = 0; i < Math.min(oyuncuKartlar.size(), bilgisayarKartlar.size()); i++) {
            SavasAraclari oyuncuKart = oyuncuKartlar.get(i);
            SavasAraclari bilgisayarKart = bilgisayarKartlar.get(i);

            // Oyuncu kartının bilgisayar kartına saldırı değeri
            int oyuncuSaldiri = saldirimiktarihesaplama(oyuncuKart, bilgisayarKart);
            bilgisayarKart.durumGuncelle(oyuncuSaldiri);

            if (bilgisayarKart.getDayaniklilik() <= 0) {
                // Bilgisayar kartı elendi, oyuncunun kartı seviye puanı ve skoru güncellenir
                int seviyeArtisi = Math.max(bilgisayarKart.getSeviyePuani(), 10);
                oyuncuKart.setSeviyePuani(oyuncuKart.getSeviyePuani() + seviyeArtisi);
                oyuncu.setSkor(oyuncu.getSkor() + seviyeArtisi);
                System.out.println("Oyuncu kartı " + oyuncuKart.getAltsinif() + ", bilgisayar kartı " + bilgisayarKart.getAltsinif() + " kartını eledi!");
            }

            // Bilgisayar kartının oyuncu kartına saldırı değeri
            int bilgisayarSaldiri = saldirimiktarihesaplama(bilgisayarKart, oyuncuKart);
            oyuncuKart.durumGuncelle(bilgisayarSaldiri);

            if (oyuncuKart.getDayaniklilik() <= 0) {
                // Oyuncu kartı elendi, bilgisayarın kartı seviye puanı ve skoru güncellenir
                int seviyeArtisi = Math.max(oyuncuKart.getSeviyePuani(), 10);
                bilgisayarKart.setSeviyePuani(bilgisayarKart.getSeviyePuani() + seviyeArtisi);
                bilgisayar.setSkor(bilgisayar.getSkor() + seviyeArtisi);
                System.out.println("Bilgisayar kartı " + bilgisayarKart.getAltsinif() + ", oyuncu kartı " + oyuncuKart.getAltsinif() + " kartını eledi!");
            }
        }

        // Dayanıklılığı sıfıra düşen kartları listelerden çıkartma
        oyuncu.eldekiKartlariGuncelle();
        bilgisayar.eldekiKartlariGuncelle();
    }


    // Saldırı değeri hesaplama fonksiyonu
    private int saldirimiktarihesaplama(SavasAraclari saldiranKart, SavasAraclari savunmaKart) {
        int saldiriDegeri = saldiranKart.getVurus();

        // Saldıran kartın avantajı varsa saldırı gücüne ekleyin
        if (saldiranKart instanceof Hava && savunmaKart instanceof Kara) {
            saldiriDegeri += ((Hava) saldiranKart).getKaraVurusAvantaji();
        } else if (saldiranKart instanceof Hava && savunmaKart instanceof Deniz) {
            saldiriDegeri += ((Hava) saldiranKart).getDenizVurusAvantaji();
        } else if (saldiranKart instanceof Kara && savunmaKart instanceof Deniz) {
            saldiriDegeri += ((Kara) saldiranKart).getDenizVurusAvantaji();
        } else if (saldiranKart instanceof Kara && savunmaKart instanceof Hava) {
            saldiriDegeri += ((Kara) saldiranKart).getHavaVurusAvantaji();
        } else if (saldiranKart instanceof Deniz && savunmaKart instanceof Kara) {
            saldiriDegeri += ((Deniz) saldiranKart).getKaraVurusAvantaji();
        } else if (saldiranKart instanceof Deniz && savunmaKart instanceof Hava) {
            saldiriDegeri += ((Deniz) saldiranKart).getHavaVurusAvantaji();
        }

        return saldiriDegeri;
    }




}




