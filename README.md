# Okuma Takip Uygulaması

Java Swing ile geliştirilen bir masaüstü kitap takip uygulaması. Nesne Yönelimli Programlama I dersi kapsamında iki kişilik ekip tarafından hazırlanmıştır.

## Özellikler

- Kitap ekleme, düzenleme, silme ve arama
- Basılı ve dijital kitapları takip etme
- Tarih, sayfa sayısı ve süre bazında okuma kaydı
- Otomatik ilerleme yüzdesi ve okuma hızı hesabı
- Kitap puanlama, alıntı ve kişisel not ekleme
- Yıllık okuma hedefi ve okuma istatistikleri
- Metin dosyası üzerinden kayıt ve geri yükleme

## Kullanılan teknolojiler

Java, Swing, Eclipse, ArrayList, Scanner ve PrintWriter.

## Sınıf yapısı

| Sınıf | Sorumluluk |
| --- | --- |
| Kitap | Kitap bilgileri, okuma ilerlemesi ve hesaplamalar |
| OkumaKaydi | Tarih, okunan sayfa ve süre |
| Alinti | Alıntı metni ve kişisel not |
| Kutuphane | Kitap listesi, arama, istatistikler ve dosya işlemleri |
| KitapUygulamasi | Swing arayüzü ve olay yönetimi |

## Çalıştırma

Orijinal Eclipse projesi Java 25 kullanacak şekilde ayarlanmıştır.

1. Depoyu klonlayın veya ZIP olarak indirin.
2. Eclipse'te **File → Import → Existing Projects into Workspace** yoluyla projeyi içe aktarın.
3. Projenin JDK 25 ile yapılandırıldığından emin olun.
4. `src/okumatakip/KitapUygulamasi.java` dosyasını **Run As → Java Application** ile çalıştırın.

Uygulama, ilk çalıştırmada çalışma dizininde `kitaplar.txt` oluşturur. Harici kütüphane veya veritabanı gerekmez.

## Bilinen sınırlamalar

- Yıllık hedef hesabı yalnızca ilgili yılı değil, bütün tamamlanan kitapları sayar.
- Tarih alanının biçimi doğrulanmaz.

Bu depo proje kaynak kodlarını içerir; kişisel okuma verileri, derleme çıktıları ve ders teslim videosu dahil edilmemiştir.
