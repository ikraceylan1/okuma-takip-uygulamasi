package okumatakip;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Kutuphane {
    private ArrayList<Kitap> kitaplar;
    private int yillikHedef;

    public Kutuphane() {
        kitaplar = new ArrayList<Kitap>();
        yillikHedef = 0;
    }

    public void kitapEkle(Kitap kitap) {
        kitaplar.add(kitap);
    }

    public boolean kitapSil(Kitap kitap) {
        return kitaplar.remove(kitap);
    }

    public int kitapSayisi() {
        return kitaplar.size();
    }

    // Listenin tamamını verir (pencerede göstermek için)
    public ArrayList<Kitap> hepsiniGetir() {
        return kitaplar;
    }

    // Başlıkta, yazarda, türde veya durumda aranan yazıyı içeren kitapları bulur
    public ArrayList<Kitap> ara(String aranan) {
        ArrayList<Kitap> bulunanlar = new ArrayList<Kitap>();
        String a = aranan.toLowerCase();
        for (int i = 0; i < kitaplar.size(); i++) {
            Kitap k = kitaplar.get(i);
            if (k.getBaslik().toLowerCase().contains(a)
                    || k.getYazar().toLowerCase().contains(a)
                    || k.getTur().toLowerCase().contains(a)
                    || k.getDurum().toLowerCase().contains(a)) {
                bulunanlar.add(k);
            }
        }
        return bulunanlar;
    }

    // ---------- İstatistik ----------

    public int toplamOkunanSayfa() {
        int toplam = 0;
        for (int i = 0; i < kitaplar.size(); i++) {
            toplam += kitaplar.get(i).getOkunanSayfa();
        }
        return toplam;
    }

    public int bitenKitapSayisi() {
        int sayac = 0;
        for (int i = 0; i < kitaplar.size(); i++) {
            if (kitaplar.get(i).getDurum().equals("Bitti")) {
                sayac++;
            }
        }
        return sayac;
    }

    // En çok sayfa okunan türü bulur
    public String enCokOkunanTur() {
        String enIyiTur = "-";
        int enCok = 0;
        for (int i = 0; i < kitaplar.size(); i++) {
            String tur = kitaplar.get(i).getTur();
            int toplam = 0;
            for (int j = 0; j < kitaplar.size(); j++) {
                if (kitaplar.get(j).getTur().equalsIgnoreCase(tur)) {
                    toplam += kitaplar.get(j).getOkunanSayfa();
                }
            }
            if (toplam > enCok) {
                enCok = toplam;
                enIyiTur = tur;
            }
        }
        return enIyiTur;
    }

    // ---------- Yıllık hedef ----------

    public boolean setYillikHedef(int hedef) {
        if (hedef <= 0) {
            return false;
        }
        yillikHedef = hedef;
        return true;
    }

    public int getYillikHedef() {
        return yillikHedef;
    }

    // Biten kitap sayısının hedefin yüzde kaçı olduğunu verir
    public int hedefYuzdesi() {
        if (yillikHedef == 0) {
            return 0;
        }
        return bitenKitapSayisi() * 100 / yillikHedef;
    }

    // ---------- Dosya işlemleri ----------

    // Dosyada ; işareti ayraç olduğu için yazıların içindeki ; işaretini , yapıyoruz
    private String temiz(String yazi) {
        return yazi.replace(";", ",");
    }

    public void dosyayaKaydet(String dosyaAdi) {
        try {
            PrintWriter yazici = new PrintWriter(dosyaAdi);
            yazici.println("HEDEF;" + yillikHedef);
            for (int i = 0; i < kitaplar.size(); i++) {
                Kitap k = kitaplar.get(i);
                yazici.println("KITAP;" + temiz(k.getBaslik()) + ";" + temiz(k.getYazar()) + ";"
                        + temiz(k.getTur()) + ";" + k.getSayfaSayisi() + ";"
                        + temiz(k.getBicim()) + ";" + k.getPuan());
                for (int j = 0; j < k.getOkumaKayitlari().size(); j++) {
                    OkumaKaydi o = k.getOkumaKayitlari().get(j);
                    yazici.println("KAYIT;" + temiz(o.getTarih()) + ";" + o.getSayfa() + ";"
                            + o.getSureDakika());
                }
                for (int j = 0; j < k.getAlintilar().size(); j++) {
                    Alinti a = k.getAlintilar().get(j);
                    yazici.println("ALINTI;" + temiz(a.getMetin()) + ";" + temiz(a.getKisiselNot()));
                }
                if (k.getDurum().equals("Bırakıldı")) {
                    yazici.println("BIRAKILDI");
                }
            }
            yazici.close();
        } catch (FileNotFoundException hata) {
            System.out.println("Dosya yazılamadı: " + hata.getMessage());
        }
    }

    public void dosyadanYukle(String dosyaAdi) {
        File dosya = new File(dosyaAdi);
        if (!dosya.exists()) {
            return;
        }
        try {
            Scanner okuyucu = new Scanner(dosya);
            Kitap sonKitap = null;
            while (okuyucu.hasNextLine()) {
                String[] p = okuyucu.nextLine().split(";", -1);
                if (p[0].equals("HEDEF") && p.length == 2) {
                    yillikHedef = Integer.parseInt(p[1]);
                } else if (p[0].equals("KITAP") && p.length == 7) {
                    sonKitap = new Kitap(p[1], p[2], p[3], Integer.parseInt(p[4]), p[5]);
                    int puan = Integer.parseInt(p[6]);
                    if (puan > 0) {
                        sonKitap.setPuan(puan);
                    }
                    kitaplar.add(sonKitap);
                } else if (p[0].equals("KAYIT") && p.length == 4 && sonKitap != null) {
                    sonKitap.okumaKaydiEkle(new OkumaKaydi(p[1], Integer.parseInt(p[2]),
                            Integer.parseInt(p[3])));
                } else if (p[0].equals("ALINTI") && p.length == 3 && sonKitap != null) {
                    sonKitap.alintiEkle(new Alinti(p[1], p[2]));
                } else if (p[0].equals("BIRAKILDI") && sonKitap != null) {
                    sonKitap.birak();
                }
            }
            okuyucu.close();
        } catch (FileNotFoundException hata) {
            System.out.println("Dosya okunamadı: " + hata.getMessage());
        } catch (NumberFormatException hata) {
            System.out.println("Dosyadaki bir sayı bozuk: " + hata.getMessage());
        }
    }
}