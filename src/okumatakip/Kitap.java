package okumatakip;

import java.util.ArrayList;

public class Kitap {
    private String baslik;
    private String yazar;
    private String tur;
    private String bicim;
    private int sayfaSayisi;
    private int okunanSayfa;
    private int puan;
    private String durum;
    private ArrayList<OkumaKaydi> okumaKayitlari;
    private ArrayList<Alinti> alintilar;

    // Kurucu: yeni kitap oluşturulurken bu bilgiler alınır
    public Kitap(String baslik, String yazar, String tur, int sayfaSayisi, String bicim) {
        this.baslik = baslik;
        this.yazar = yazar;
        this.tur = tur;
        this.sayfaSayisi = sayfaSayisi;
        this.bicim = bicim;
        this.okunanSayfa = 0;
        this.puan = 0;
        this.durum = "Okunacak";
        this.okumaKayitlari = new ArrayList<OkumaKaydi>();
        this.alintilar = new ArrayList<Alinti>();
    }

    public String getBaslik() {
        return baslik;
    }

    public String getYazar() {
        return yazar;
    }

    public String getTur() {
        return tur;
    }

    public String getBicim() {
        return bicim;
    }

    public int getSayfaSayisi() {
        return sayfaSayisi;
    }

    public int getOkunanSayfa() {
        return okunanSayfa;
    }

    public int getPuan() {
        return puan;
    }

    public String getDurum() {
        return durum;
    }

    public ArrayList<OkumaKaydi> getOkumaKayitlari() {
        return okumaKayitlari;
    }

    public ArrayList<Alinti> getAlintilar() {
        return alintilar;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public void setTur(String tur) {
        this.tur = tur;
    }

    public void setBicim(String bicim) {
        this.bicim = bicim;
    }

    // Sayfa sayısı 0'dan büyük olmalı ve okunan sayfadan küçük olamaz
    public boolean setSayfaSayisi(int sayfaSayisi) {
        if (sayfaSayisi <= 0 || sayfaSayisi < okunanSayfa) {
            return false;
        }
        this.sayfaSayisi = sayfaSayisi;
        durumuGuncelle();
        return true;
    }

    // Puan 1 ile 5 arasında olmalı
    public boolean setPuan(int puan) {
        if (puan < 1 || puan > 5) {
            return false;
        }
        this.puan = puan;
        return true;
    }

    // Yeni okuma kaydı ekler. Toplam sayfayı aşıyorsa false döner.
    public boolean okumaKaydiEkle(OkumaKaydi kayit) {
        if (kayit.getSayfa() <= 0 || okunanSayfa + kayit.getSayfa() > sayfaSayisi) {
            return false;
        }
        okunanSayfa += kayit.getSayfa();
        okumaKayitlari.add(kayit);
        durumuGuncelle();
        return true;
    }

    public void alintiEkle(Alinti alinti) {
        alintilar.add(alinti);
    }

    // Kitabı bıraktım durumuna getirir
    public void birak() {
        durum = "Bırakıldı";
    }

    // Durumu okunan sayfaya göre belirler
    private void durumuGuncelle() {
        if (okunanSayfa == sayfaSayisi) {
            durum = "Bitti";
        } else if (okunanSayfa > 0) {
            durum = "Okunuyor";
        } else {
            durum = "Okunacak";
        }
    }

    // Kitabın yüzde kaçı okundu
    public double ilerlemeYuzdesi() {
        return okunanSayfa * 100.0 / sayfaSayisi;
    }

    // Dakikada kaç sayfa okunduğunu hesaplar (okuma kayıtlarına göre)
    public double dakikadaSayfa() {
        int toplamSure = 0;
        for (int i = 0; i < okumaKayitlari.size(); i++) {
            toplamSure += okumaKayitlari.get(i).getSureDakika();
        }
        if (toplamSure == 0) {
            return 0;
        }
        return okunanSayfa * 1.0 / toplamSure;
    }

    // Kitabı tek satır yazı olarak verir (listede göstermek için)
    public String ozet() {
        String s = baslik + " - " + yazar + " (" + tur + ", " + bicim + ") | "
                + okunanSayfa + "/" + sayfaSayisi + " sayfa | %" + (int) ilerlemeYuzdesi()
                + " | " + durum;
        if (puan > 0) {
            s += " | Puan: " + puan;
        }
        if (dakikadaSayfa() > 0) {
            s += " | " + Math.round(dakikadaSayfa() * 10) / 10.0 + " sayfa/dk";
        }
        return s;
    }

    // Okuma kayıtlarını ve alıntıları alt alta yazar (ayrıntı penceresi için)
    public String detay() {
        String s = ozet() + "\n\nOkuma kayıtları:\n";
        if (okumaKayitlari.size() == 0) {
            s += "  (kayıt yok)\n";
        }
        for (int i = 0; i < okumaKayitlari.size(); i++) {
            s += "  - " + okumaKayitlari.get(i).ozet() + "\n";
        }
        s += "\nAlıntılar:\n";
        if (alintilar.size() == 0) {
            s += "  (alıntı yok)\n";
        }
        for (int i = 0; i < alintilar.size(); i++) {
            Alinti a = alintilar.get(i);
            s += "  - \"" + a.getMetin() + "\"";
            if (!a.getKisiselNot().isEmpty()) {
                s += "  (Not: " + a.getKisiselNot() + ")";
            }
            s += "\n";
        }
        return s;
    }
}