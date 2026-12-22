package okumatakip;

public class OkumaKaydi {
    private String tarih;
    private int sayfa;
    private int sureDakika;

    public OkumaKaydi(String tarih, int sayfa, int sureDakika) {
        this.tarih = tarih;
        this.sayfa = sayfa;
        this.sureDakika = sureDakika;
    }

    public String getTarih() {
        return tarih;
    }

    public int getSayfa() {
        return sayfa;
    }

    public int getSureDakika() {
        return sureDakika;
    }

    public String ozet() {
        return tarih + ": " + sayfa + " sayfa, " + sureDakika + " dakika";
    }
}
