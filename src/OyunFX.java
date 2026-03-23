import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class OyunFX extends Application {
    private Oyuncu kullanici; // Kullanıcı
    private Oyuncu bilgisayar; // Bilgisayar
    private Oyun oyun; // Oyun mantığı
    private BorderPane root; // Ana layout
    private HBox kullaniciKartPane; // Kullanıcının kartlarını göstermek için
    private HBox bilgisayarKartPane; // Bilgisayarın kartlarını göstermek için
    private Text bilgiMesaji; // Oyun durumu mesajları
    private Text sonMesaj;//Bitti mesajı

    private int turSayisi = 1; // Şu anki tur
    private static final int maksimumtur= 5; // Maksimum tur sayısı
    private final Set<SavasAraclari> tumTurlardaSecilenKartlar = new HashSet<>(); // Tüm turlarda seçilen kartlar

    @Override
    public void start(Stage primaryStage) {
        // Oyuncu ve bilgisayarı başlat
        kullanici = new Oyuncu(Oyun.oyuncuID, Oyun.oyuncuAdi, 0);
        bilgisayar = new Oyuncu();
        oyun = new Oyun();

        // Kartları dağıt
        Oyun.kartlariDagit(kullanici, kullanici.getSkor());
        Oyun.kartlariDagit(bilgisayar, bilgisayar.getSkor());

        // Ana pencere ayarları
        primaryStage.setTitle("Savaş Kartları Oyunu");
        root = new BorderPane();

        // Arka plan resmi yolu
        String arkaPlanResmiYolu = "file:C:/Users/Semih/Desktop/javagrafik deneme5/javagrafik deneme5/resimler/background.png"; // Arka plan resminin yolu
        Image arkaPlanResmi = new Image(arkaPlanResmiYolu); // Resmi yükle
        BackgroundImage backgroundImage = new BackgroundImage(
                arkaPlanResmi,
                BackgroundRepeat.NO_REPEAT, // Arka plan resmini te krar etmesin
                BackgroundRepeat.NO_REPEAT, // Arka plan resmini tekrar etmesin
                BackgroundPosition.CENTER,  // Resmi ortala
                BackgroundSize.DEFAULT       // Resmi normal boyutlarında tut
        );
        root.setBackground(new Background(backgroundImage)); // Arka planı root'a ekle

        // Kullanıcının Kartlarını Göster
        kullaniciKartPane = new HBox(10);
        bilgisayarKartPane = new HBox(10);
        bilgiMesaji = new Text("Kartlarınızı seçin! (Tur " + turSayisi + " / " + maksimumtur + ")");


        root.setBottom(kullaniciKartPane);
        root.setTop(bilgisayarKartPane);
        root.setCenter(bilgiMesaji);

        kartlarıgoster(); // İlk kartları göster

        // Sahne ve pencereyi ayarla
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }



    private void kartlarıgoster() {
        // Kullanıcı kartlarını güncelle
        kullaniciKartPane.getChildren().clear();

        for (SavasAraclari kart : kullanici.getEldekiKartlar()) {
            // Kart resmi yolu
            String kartAdı = kart.getAltsinif();
            String imagePath = "file:C:/Users/Semih/Desktop/javagrafik deneme5/javagrafik deneme5/resimler/" + kartAdı + ".png";
            Image image = null;

            // Dosya var mı diye kontrol et
            File file = new File(imagePath);
            if (file.exists()) {
                image = new Image(imagePath);  // Resmi yükle
            } else {
                image = new Image(imagePath); // Varsayılan resim
            }

            // Resmi gösteren ImageView oluştur
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(100);  // Resmin genişliği
            imageView.setFitHeight(150);  // Resmin yüksekliği
            imageView.setPreserveRatio(true);  // Oranları koruyarak boyutlandır

            // Kartın dayanıklılığını gösteren Text
            Text dayanıklılıkMetin = new Text("Dayanıklılık: " + kart.getDayaniklilik());
            dayanıklılıkMetin.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            dayanıklılıkMetin.setTranslateY(-30); // Dayanıklılık yazısını yukarı kaydır

            // Kart butonunu oluştur
            Button kartButton = new Button();
            kartButton.setPrefSize(100, 150);
            kartButton.setGraphic(imageView);  // Butona resmini ekle

            // Kartın seçilmiş veya kullanılmış olup olmadığını kontrol et
            if (kullanici.getKullanilanKartlar().contains(kart)) {
                // Daha önce kullanılmış kartlar kilitlenir ama seçilebilir hale getirilir
                kartButton.setDisable(false);
                kartButton.setStyle("-fx-opacity: 0.5;"); // Saydam yap
            }
            if (kullanici.getSecilenKartlar().contains(kart)) {
                // O tur seçilen kartlar tamamen kilitlenir
                kartButton.setDisable(true);
                kartButton.setStyle("-fx-opacity: 0.3;"); // Daha belirgin bir saydamlık
            }

            kartButton.setOnAction(e -> {
                if (kullanici.getSecilenKartlar().size() < 3 && !kullanici.getSecilenKartlar().contains(kart)) {
                    kullanici.getSecilenKartlar().add(kart);
                    kartButton.setDisable(true); // Kart seçildikten sonra devre dışı bırak
                    kartButton.setStyle("-fx-opacity: 0.3;"); // Seçilen kartı daha saydam yap
                }

                // Eğer tüm kartlar kullanıldıysa, kullanılmış kartların kilidini aç
                if (kullanici.getKullanilanKartlar().size() + kullanici.getSecilenKartlar().size() == kullanici.getEldekiKartlar().size()) {
                    kullanici.getKullanilanKartlar().clear(); // Kullanılmış kartları sıfırla
                    kartlarıgoster(); // Kilitleri sıfırla ve arayüzü güncelle
                }

                // Kart seçimi tamamlandıysa saldırı işlemini başlat
                if (kullanici.getSecilenKartlar().size() == 3) {
                    kullanici.getKullanilanKartlar().addAll(kullanici.getSecilenKartlar()); // Seçilen kartları kullanılmışlara ekle
                    saldirifonksiyonu();
                }
            });

            // Kart butonunun altına dayanıklılığı eklemek için VBox kullanıyoruz
            VBox kartContainer = new VBox(5, kartButton, dayanıklılıkMetin);
            kartContainer.setStyle("-fx-alignment: center;");

            // Kartı kullanıcının kart pane'ine ekle
            kullaniciKartPane.getChildren().add(kartContainer);
        }

        // Bilgisayar kartlarını güncelle (resimsiz olarak)
        bilgisayarKartPane.getChildren().clear();
        for (int i = 0; i < bilgisayar.getEldekiKartlar().size(); i++) {
            Button kartButton = new Button("Bilgisayar Kartı");
            kartButton.setPrefSize(100, 150);
            bilgisayarKartPane.getChildren().add(kartButton);
        }
    }

    private void saldirifonksiyonu() {
        // Bilgisayarın kart seçmesini sağla
        bilgisayar.kartSec();

        // Saldırı işlemi
        oyun.SaldiriHesapla(kullanici, bilgisayar);

        // Hamle sonrası herhangi bir oyuncunun kart sayısı 1'e düştü mü kontrol et
        if (kullanici.getEldekiKartlar().size() == 1 || bilgisayar.getEldekiKartlar().size() == 1) {
            if (kullanici.getEldekiKartlar().size() == 1) {
                kullanici.kartEkle(Oyun.rastgeleKartVer(kullanici.getSkor()));
                kullanici.kartEkle(Oyun.rastgeleKartVer(kullanici.getSkor()));
            } else if (bilgisayar.getEldekiKartlar().size() == 1) {
                bilgisayar.kartEkle(Oyun.rastgeleKartVer(bilgisayar.getSkor()));
                bilgisayar.kartEkle(Oyun.rastgeleKartVer(bilgisayar.getSkor()));
            }
            oyunbitisi(); // Kart sayısı 1'e düştüğünde oyunu sona erdir
            return;
        }

        // Yeni kartlar ekle
        kullanici.kartEkle(Oyun.rastgeleKartVer(kullanici.getSkor()));
        bilgisayar.kartEkle(Oyun.rastgeleKartVer(bilgisayar.getSkor()));

        // Tur sonu durumu yazdır
        oyun.dosyayayazdir(turSayisi, kullanici, bilgisayar);

        // Turu güncelle
        turSayisi++;
        if (turSayisi > maksimumtur) {
            oyunbitisi(); // Maksimum tur sayısına ulaşıldıysa oyunu sona erdir
        } else {
            // Yeni tur için arayüzü güncelle
            bilgiMesaji.setText("Kartlarınızı seçin! (Tur " + turSayisi + " / " + maksimumtur + ")");
            kullanici.getSecilenKartlar().clear(); // Seçilen kartları sıfırla
            kartlarıgoster(); // Yeni tur kartlarını göster
        }
    }

    private void oyunbitisi() {
        // Kazananı belirle ve mesajı oluştur
        StringBuilder mesaj = new StringBuilder();
        Oyun.kazanankisi(kullanici, bilgisayar); // Oyun sınıfındaki kazananBelirle fonksiyonunu çağır

        // Duruma göre kazananı yaz
        if (kullanici.getEldekiKartlar().isEmpty()) {
            mesaj.append("Bilgisayar tüm kartları eledi ve oyunu kazandı!\n");
        } else if (bilgisayar.getEldekiKartlar().isEmpty()) {
            mesaj.append("Kullanıcı tüm kartları eledi ve oyunu kazandı!\n");
        } else if (kullanici.getSkor() > bilgisayar.getSkor()) {
            mesaj.append("Kullanıcı skoru daha yüksek, oyunu kazandı!\n");
        } else if (bilgisayar.getSkor() > kullanici.getSkor()) {
            mesaj.append("Bilgisayar skoru daha yüksek, oyunu kazandı!\n");
        } else if(bilgisayar.toplamDayaniklilik() > kullanici.toplamDayaniklilik()) {
            mesaj.append("Bilgisayar dayanıklılıgı daha yüksek, oyunu kazandı!");
        } else if(kullanici.toplamDayaniklilik() > bilgisayar.toplamDayaniklilik()){
                mesaj.append("Kullanıcı skoru daha yüksek, oyunu kazandı!");
        }
        else
        {
            mesaj.append("Oyun berabere!\n");
        }

        // Skor bilgilerini ekle
        mesaj.append("\nSon Skorlar:\n");
        mesaj.append("Kullanıcı: ").append(kullanici.getSkor()).append("\n");
        mesaj.append("Bilgisayar: ").append(bilgisayar.getSkor()).append("\n");

        // Mesajı bir alert ile göster
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Oyun Bitti!");
        alert.setHeaderText("Kazanan Belirlendi!");
        alert.setContentText(mesaj.toString());
        alert.showAndWait();

        // Arayüzü temizle ve oyun sonu durumunu belirt
        Font arialBoldFont = Font.font("Arial", FontWeight.EXTRA_BOLD, 50);

        sonMesaj =  new Text("OYUN SONA ERDİ!");
        root.setCenter(sonMesaj);


        sonMesaj.setFont(arialBoldFont);


        kullaniciKartPane.getChildren().clear();
        bilgisayarKartPane.getChildren().clear();
    }


    /*public static void main(String[] args) {
        launch(args);
    }*/
}