package okumatakip;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

public class KitapUygulamasi {
    // Renkler ve yazı tipleri (görünümü buradan değiştirebilirsin)
    private static final Color ARKA = new Color(247, 243, 238);
    private static final Color KART = Color.WHITE;
    private static final Color ANA = new Color(200, 98, 94);
    private static final Color ANA_ACIK = new Color(244, 222, 216);
    private static final Color KENAR = new Color(228, 219, 208);
    private static final Color YAZI = new Color(59, 47, 47);
    private static final Color SOLUK = new Color(138, 127, 120);
    private static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font KALIN = new Font("Segoe UI", Font.BOLD, 14);

    private JFrame pencere;
    private Kutuphane kutuphane;
    private String dosyaAdi = "kitaplar.txt";
    private ArrayList<Kitap> gorunenKitaplar;
    private DefaultListModel<String> listeModeli;
    private JList<String> liste;

    // Kitap bilgileri
    private JTextField baslikKutusu;
    private JTextField yazarKutusu;
    private JTextField turKutusu;
    private JTextField sayfaKutusu;
    private JComboBox<String> bicimKutusu;
    // Okuma kaydı
    private JTextField tarihKutusu;
    private JTextField okunanKutusu;
    private JTextField sureKutusu;
    // Puan ve alıntı
    private JTextField puanKutusu;
    private JTextField alintiKutusu;
    private JTextField notKutusu;
    // Arama ve hedef
    private JTextField aramaKutusu;
    private JTextField hedefKutusu;
    private JLabel istatistikEtiketi;
    private JLabel hedefEtiketi;
    private JProgressBar ilerlemeCubugu;

    public KitapUygulamasi() {
        kutuphane = new Kutuphane();
        kutuphane.dosyadanYukle(dosyaAdi);
        gorunenKitaplar = kutuphane.hepsiniGetir();

        pencere = new JFrame("Okuma Takip Uygulaması");
        pencere.setSize(1200, 780);
        pencere.setExtendedState(JFrame.MAXIMIZED_BOTH);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pencere.setLocationRelativeTo(null);
        pencere.setLayout(new BorderLayout());
        pencere.getContentPane().setBackground(ARKA);

        // ---------- ÜST: başlık ----------
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(new Color(243, 227, 221));
        ustPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, KENAR),
                BorderFactory.createEmptyBorder(14, 20, 14, 20)));
        JLabel baslikEtiketi = new JLabel("Okuma Takip Uygulaması");
        baslikEtiketi.setFont(new Font("Georgia", Font.BOLD, 26));
        baslikEtiketi.setForeground(YAZI);
        JLabel altYazi = new JLabel("Okuduklarını, ilerlemeni ve alıntılarını tek yerde topla");
        altYazi.setFont(NORMAL);
        altYazi.setForeground(SOLUK);
        JPanel yaziPaneli = yeniPanel(new GridLayout(2, 1, 0, 2));
        yaziPaneli.add(baslikEtiketi);
        yaziPaneli.add(altYazi);
        ustPanel.add(yaziPaneli, BorderLayout.WEST);

        // ---------- ORTA: kitap listesi ----------
        listeModeli = new DefaultListModel<String>();
        liste = new JList<String>(listeModeli);
        liste.setFont(NORMAL);
        liste.setForeground(YAZI);
        liste.setFixedCellHeight(54);
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        liste.setSelectionBackground(ANA_ACIK);
        liste.setSelectionForeground(YAZI);
        JScrollPane listeKaydirma = new JScrollPane(liste);
        listeKaydirma.setBorder(null);
        JLabel listeBasligi = new JLabel("Kitaplarım");
        listeBasligi.setFont(KALIN);
        listeBasligi.setForeground(ANA);
        JPanel listeKarti = new JPanel(new BorderLayout(0, 8));
        listeKarti.setBackground(KART);
        listeKarti.setBorder(kartCercevesi());
        listeKarti.add(listeBasligi, BorderLayout.NORTH);
        listeKarti.add(listeKaydirma, BorderLayout.CENTER);

        // ---------- SAĞ: kitap bilgileri ----------
        baslikKutusu = yeniKutu(0);
        yazarKutusu = yeniKutu(0);
        turKutusu = yeniKutu(0);
        sayfaKutusu = yeniKutu(0);
        bicimKutusu = new JComboBox<String>(new String[] { "Basılı", "Dijital" });
        bicimKutusu.setFont(NORMAL);
        bicimKutusu.setBackground(Color.WHITE);

        JPanel kitapForm = yeniPanel(new GridLayout(5, 2, 8, 8));
        kitapForm.add(etiket("Başlık:"));
        kitapForm.add(baslikKutusu);
        kitapForm.add(etiket("Yazar:"));
        kitapForm.add(yazarKutusu);
        kitapForm.add(etiket("Tür:"));
        kitapForm.add(turKutusu);
        kitapForm.add(etiket("Sayfa sayısı:"));
        kitapForm.add(sayfaKutusu);
        kitapForm.add(etiket("Biçim:"));
        kitapForm.add(bicimKutusu);

        JButton ekleDugmesi = yeniDugme("Kitap Ekle", true);
        JButton degistirDugmesi = yeniDugme("Seçiliyi Değiştir", false);
        JButton silDugmesi = yeniDugme("Seçiliyi Sil", false);
        JButton temizleDugmesi = yeniDugme("Kutuları Temizle", false);
        JPanel kitapDugmeleri = yeniPanel(new GridLayout(2, 2, 8, 8));
        kitapDugmeleri.add(ekleDugmesi);
        kitapDugmeleri.add(degistirDugmesi);
        kitapDugmeleri.add(silDugmesi);
        kitapDugmeleri.add(temizleDugmesi);

        // ---------- SAĞ: okuma kaydı ----------
        tarihKutusu = yeniKutu(0);
        tarihKutusu.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        okunanKutusu = yeniKutu(0);
        sureKutusu = yeniKutu(0);

        JPanel kayitForm = yeniPanel(new GridLayout(3, 2, 8, 8));
        kayitForm.add(etiket("Tarih:"));
        kayitForm.add(tarihKutusu);
        kayitForm.add(etiket("Okunan sayfa:"));
        kayitForm.add(okunanKutusu);
        kayitForm.add(etiket("Süre (dakika):"));
        kayitForm.add(sureKutusu);

        JButton kayitDugmesi = yeniDugme("Okuma Kaydı Ekle", true);
        JButton birakDugmesi = yeniDugme("Kitabı Bıraktım", false);
        JPanel kayitDugmeleri = yeniPanel(new GridLayout(1, 2, 8, 8));
        kayitDugmeleri.add(kayitDugmesi);
        kayitDugmeleri.add(birakDugmesi);

        // ---------- SAĞ: puan ve alıntı ----------
        puanKutusu = yeniKutu(0);
        alintiKutusu = yeniKutu(0);
        notKutusu = yeniKutu(0);

        JPanel puanForm = yeniPanel(new GridLayout(3, 2, 8, 8));
        puanForm.add(etiket("Puan (1-5):"));
        puanForm.add(puanKutusu);
        puanForm.add(etiket("Alıntı:"));
        puanForm.add(alintiKutusu);
        puanForm.add(etiket("Notum:"));
        puanForm.add(notKutusu);

        JButton puanDugmesi = yeniDugme("Puan Ver", true);
        JButton alintiDugmesi = yeniDugme("Alıntı Ekle", true);
        JButton ayrintiDugmesi = yeniDugme("Ayrıntılar", false);
        JPanel puanDugmeleri = yeniPanel(new GridLayout(1, 3, 8, 8));
        puanDugmeleri.add(puanDugmesi);
        puanDugmeleri.add(alintiDugmesi);
        puanDugmeleri.add(ayrintiDugmesi);

        JPanel sagPanel = yeniPanel(null);
        sagPanel.setLayout(new BoxLayout(sagPanel, BoxLayout.Y_AXIS));
        sagPanel.add(bolum("Kitap Bilgileri", kitapForm, kitapDugmeleri));
        sagPanel.add(Box.createVerticalStrut(10));
        sagPanel.add(bolum("Okuma Kaydı (seçili kitap için)", kayitForm, kayitDugmeleri));
        sagPanel.add(Box.createVerticalStrut(10));
        sagPanel.add(bolum("Puan ve Alıntı (seçili kitap için)", puanForm, puanDugmeleri));
        JScrollPane sagKaydirma = new JScrollPane(sagPanel);
        sagKaydirma.setBorder(null);
        sagKaydirma.getViewport().setBackground(ARKA);
        sagKaydirma.setPreferredSize(new Dimension(440, 100));

        // ---------- ALT: arama, hedef, istatistik ----------
        aramaKutusu = yeniKutu(18);
        JButton araDugmesi = yeniDugme("Ara", true);
        JButton tumuDugmesi = yeniDugme("Tümünü Göster", false);
        JPanel aramaSatiri = yeniPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        aramaSatiri.add(etiket("Ara (başlık, yazar, tür veya durum):"));
        aramaSatiri.add(aramaKutusu);
        aramaSatiri.add(araDugmesi);
        aramaSatiri.add(tumuDugmesi);

        istatistikEtiketi = new JLabel();
        istatistikEtiketi.setFont(KALIN);
        istatistikEtiketi.setForeground(YAZI);
        hedefEtiketi = new JLabel();
        hedefEtiketi.setFont(KALIN);
        hedefEtiketi.setForeground(ANA);
        ilerlemeCubugu = new JProgressBar(0, 100);
        ilerlemeCubugu.setForeground(ANA);
        ilerlemeCubugu.setBackground(new Color(236, 228, 220));
        ilerlemeCubugu.setBorderPainted(false);
        ilerlemeCubugu.setPreferredSize(new Dimension(240, 18));

        hedefKutusu = yeniKutu(5);
        if (kutuphane.getYillikHedef() > 0) {
            hedefKutusu.setText("" + kutuphane.getYillikHedef());
        }
        JButton hedefDugmesi = yeniDugme("Hedefi Belirle", true);
        JPanel hedefSatiri = yeniPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        hedefSatiri.add(etiket("Bu yıl okunacak kitap sayısı:"));
        hedefSatiri.add(hedefKutusu);
        hedefSatiri.add(hedefDugmesi);
        hedefSatiri.add(hedefEtiketi);
        hedefSatiri.add(ilerlemeCubugu);

        JPanel istatistikSatiri = yeniPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        istatistikSatiri.add(istatistikEtiketi);

        JPanel altPanel = new JPanel(new GridLayout(3, 1));
        altPanel.setBackground(KART);
        altPanel.setBorder(kartCercevesi());
        altPanel.add(aramaSatiri);
        altPanel.add(hedefSatiri);
        altPanel.add(istatistikSatiri);

        // ---------- Parçaları pencereye yerleştir ----------
        JPanel ortaPanel = new JPanel(new BorderLayout(12, 0));
        ortaPanel.setBackground(ARKA);
        ortaPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));
        ortaPanel.add(listeKarti, BorderLayout.CENTER);
        ortaPanel.add(sagKaydirma, BorderLayout.EAST);

        JPanel altKap = new JPanel(new BorderLayout());
        altKap.setBackground(ARKA);
        altKap.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        altKap.add(altPanel, BorderLayout.CENTER);

        pencere.add(ustPanel, BorderLayout.NORTH);
        pencere.add(ortaPanel, BorderLayout.CENTER);
        pencere.add(altKap, BorderLayout.SOUTH);

        // ---------- OLAYLAR: düğmeye basılınca hangi metot çalışacak ----------
        ekleDugmesi.addActionListener(e -> kitapEkleOlayi());
        degistirDugmesi.addActionListener(e -> kitapDegistirOlayi());
        silDugmesi.addActionListener(e -> silOlayi());
        temizleDugmesi.addActionListener(e -> kutulariTemizle());
        kayitDugmesi.addActionListener(e -> kayitEkleOlayi());
        birakDugmesi.addActionListener(e -> birakOlayi());
        puanDugmesi.addActionListener(e -> puanVerOlayi());
        alintiDugmesi.addActionListener(e -> alintiEkleOlayi());
        ayrintiDugmesi.addActionListener(e -> ayrintiOlayi());
        araDugmesi.addActionListener(e -> araOlayi());
        tumuDugmesi.addActionListener(e -> tumunuGosterOlayi());
        hedefDugmesi.addActionListener(e -> hedefBelirleOlayi());
        liste.addListSelectionListener(e -> secimDegisti());

        listeyiYenile();
    }

    // ---------- Görünüm için yardımcı metotlar ----------

    // Kart gibi görünen çerçeve: ince kenar çizgisi ve iç boşluk
    private javax.swing.border.Border kartCercevesi() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(KENAR),
                BorderFactory.createEmptyBorder(10, 14, 12, 14));
    }

    // Arkası görünen (şeffaf) boş panel yapar
    private JPanel yeniPanel(LayoutManager duzen) {
        JPanel p = new JPanel(duzen);
        p.setOpaque(false);
        return p;
    }

    private JLabel etiket(String yazi) {
        JLabel e = new JLabel(yazi);
        e.setFont(NORMAL);
        e.setForeground(YAZI);
        return e;
    }

    private JTextField yeniKutu(int sutun) {
        JTextField kutu = new JTextField(sutun);
        kutu.setFont(NORMAL);
        kutu.setForeground(YAZI);
        kutu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(KENAR),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return kutu;
    }

    // ana == true ise renkli (gül rengi), değilse açık renkli düğme olur
    private JButton yeniDugme(String yazi, boolean ana) {
        JButton d = new JButton(yazi);
        d.setFont(NORMAL);
        d.setFocusPainted(false);
        d.setOpaque(true);
        d.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        d.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (ana) {
            d.setBackground(ANA);
            d.setForeground(Color.WHITE);
        } else {
            d.setBackground(new Color(239, 232, 224));
            d.setForeground(YAZI);
        }
        return d;
    }

    // Bir başlıklı kart yapar: üstte başlık, ortada kutular, altta düğmeler
    private JPanel bolum(String baslik, JPanel form, JPanel dugmeler) {
        JLabel baslikEtiketi = new JLabel(baslik);
        baslikEtiketi.setFont(KALIN);
        baslikEtiketi.setForeground(ANA);
        JPanel b = new JPanel(new BorderLayout(0, 10));
        b.setBackground(KART);
        b.setBorder(kartCercevesi());
        b.add(baslikEtiketi, BorderLayout.NORTH);
        b.add(form, BorderLayout.CENTER);
        b.add(dugmeler, BorderLayout.SOUTH);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, b.getPreferredSize().height));
        return b;
    }

    // Yazıdaki < > & işaretleri liste yazısını bozmasın diye değiştirilir
    private String htmlTemizle(String yazi) {
        return yazi.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // Listede görünecek iki satırlı kitap kartı yazısı
    private String listeSatiri(Kitap k) {
        String altSatir = k.getTur() + ", " + k.getBicim() + "   |   " + k.getOkunanSayfa()
                + "/" + k.getSayfaSayisi() + " sayfa   |   %" + (int) k.ilerlemeYuzdesi()
                + "   |   " + k.getDurum();
        if (k.getPuan() > 0) {
            altSatir += "   |   Puan: " + k.getPuan();
        }
        if (k.dakikadaSayfa() > 0) {
            altSatir += "   |   " + Math.round(k.dakikadaSayfa() * 10) / 10.0 + " sayfa/dk";
        }
        return "<html><b>" + htmlTemizle(k.getBaslik()) + "</b> &nbsp;-&nbsp; "
                + htmlTemizle(k.getYazar()) + "<br><font color='#8A7F78'>"
                + htmlTemizle(altSatir) + "</font></html>";
    }

    // ---------- Düğme olayları ----------

    private void kitapEkleOlayi() {
        String baslik = baslikKutusu.getText().trim();
        String yazar = yazarKutusu.getText().trim();
        String tur = turKutusu.getText().trim();
        int sayfa = sayiOku(sayfaKutusu);
        String bicim = (String) bicimKutusu.getSelectedItem();

        if (baslik.isEmpty() || yazar.isEmpty() || tur.isEmpty() || sayfa <= 0) {
            mesaj("Başlık, yazar, tür ve sayfa sayısını doğru gir.");
            return;
        }
        kutuphane.kitapEkle(new Kitap(baslik, yazar, tur, sayfa, bicim));
        kutulariTemizle();
        liste.clearSelection();
        gorunenKitaplar = kutuphane.hepsiniGetir();
        listeyiYenile();
    }

    private void kitapDegistirOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        String baslik = baslikKutusu.getText().trim();
        String yazar = yazarKutusu.getText().trim();
        String tur = turKutusu.getText().trim();
        int sayfa = sayiOku(sayfaKutusu);

        if (baslik.isEmpty() || yazar.isEmpty() || tur.isEmpty()) {
            mesaj("Başlık, yazar ve tür boş olamaz.");
            return;
        }
        if (!k.setSayfaSayisi(sayfa)) {
            mesaj("Sayfa sayısı 0'dan büyük olmalı ve okunan sayfadan ("
                    + k.getOkunanSayfa() + ") küçük olamaz.");
            return;
        }
        k.setBaslik(baslik);
        k.setYazar(yazar);
        k.setTur(tur);
        k.setBicim((String) bicimKutusu.getSelectedItem());
        listeyiYenile();
    }

    private void silOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        int cevap = JOptionPane.showConfirmDialog(pencere, "Seçili kitap silinsin mi?",
                "Silme", JOptionPane.YES_NO_OPTION);
        if (cevap != JOptionPane.YES_OPTION) {
            return;
        }
        kutuphane.kitapSil(k);
        liste.clearSelection();
        gorunenKitaplar = kutuphane.hepsiniGetir();
        listeyiYenile();
    }

    private void kutulariTemizle() {
        baslikKutusu.setText("");
        yazarKutusu.setText("");
        turKutusu.setText("");
        sayfaKutusu.setText("");
        bicimKutusu.setSelectedIndex(0);
    }

    private void kayitEkleOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        String tarih = tarihKutusu.getText().trim();
        int sayfa = sayiOku(okunanKutusu);
        int sure = sayiOku(sureKutusu);

        if (tarih.isEmpty() || sayfa <= 0 || sure <= 0) {
            mesaj("Tarih, okunan sayfa ve süreyi (dakika) doğru gir.");
            return;
        }
        if (!k.okumaKaydiEkle(new OkumaKaydi(tarih, sayfa, sure))) {
            mesaj("Okunan sayfa toplam sayfayı aşıyor. Bu kitapta en fazla "
                    + (k.getSayfaSayisi() - k.getOkunanSayfa()) + " sayfa daha okuyabilirsin.");
            return;
        }
        okunanKutusu.setText("");
        sureKutusu.setText("");
        listeyiYenile();
    }

    private void birakOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        k.birak();
        listeyiYenile();
    }

    private void puanVerOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        if (!k.setPuan(sayiOku(puanKutusu))) {
            mesaj("Puan 1 ile 5 arasında olmalı.");
            return;
        }
        puanKutusu.setText("");
        listeyiYenile();
    }

    private void alintiEkleOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        String metin = alintiKutusu.getText().trim();
        if (metin.isEmpty()) {
            mesaj("Alıntı kutusu boş olamaz.");
            return;
        }
        k.alintiEkle(new Alinti(metin, notKutusu.getText().trim()));
        alintiKutusu.setText("");
        notKutusu.setText("");
        listeyiYenile();
        mesaj("Alıntı kaydedildi. Ayrıntılar düğmesiyle görebilirsin.");
    }

    private void ayrintiOlayi() {
        Kitap k = seciliKitap();
        if (k == null) {
            return;
        }
        JTextArea alan = new JTextArea(k.detay(), 14, 50);
        alan.setEditable(false);
        alan.setLineWrap(true);
        alan.setWrapStyleWord(true);
        JOptionPane.showMessageDialog(pencere, new JScrollPane(alan),
                "Kitap Ayrıntıları", JOptionPane.PLAIN_MESSAGE);
    }

    private void araOlayi() {
        liste.clearSelection();
        gorunenKitaplar = kutuphane.ara(aramaKutusu.getText().trim());
        listeyiYenile();
    }

    private void tumunuGosterOlayi() {
        aramaKutusu.setText("");
        liste.clearSelection();
        gorunenKitaplar = kutuphane.hepsiniGetir();
        listeyiYenile();
    }

    private void hedefBelirleOlayi() {
        if (!kutuphane.setYillikHedef(sayiOku(hedefKutusu))) {
            mesaj("Hedef 0'dan büyük bir sayı olmalı.");
            return;
        }
        listeyiYenile();
    }

    // Listeden bir kitap seçilince bilgilerini kutulara doldurur
    private void secimDegisti() {
        int sira = liste.getSelectedIndex();
        if (sira == -1 || sira >= gorunenKitaplar.size()) {
            return;
        }
        Kitap k = gorunenKitaplar.get(sira);
        baslikKutusu.setText(k.getBaslik());
        yazarKutusu.setText(k.getYazar());
        turKutusu.setText(k.getTur());
        sayfaKutusu.setText("" + k.getSayfaSayisi());
        bicimKutusu.setSelectedItem(k.getBicim());
    }

    // ---------- Yardımcı metotlar ----------

    // Listede seçili olan kitabı verir. Seçili yoksa uyarı verip null döner.
    private Kitap seciliKitap() {
        int sira = liste.getSelectedIndex();
        if (sira == -1) {
            mesaj("Önce listeden bir kitap seç.");
            return null;
        }
        return gorunenKitaplar.get(sira);
    }

    // Kutudaki yazıyı sayıya çevirir. Sayı değilse -1 döner.
    private int sayiOku(JTextField kutu) {
        try {
            return Integer.parseInt(kutu.getText().trim());
        } catch (NumberFormatException hata) {
            return -1;
        }
    }

    private void mesaj(String yazi) {
        JOptionPane.showMessageDialog(pencere, yazi);
    }

    // Listeyi, alttaki yazıları baştan çizer ve dosyaya kaydeder
    private void listeyiYenile() {
        int eskiSira = liste.getSelectedIndex();
        listeModeli.clear();
        for (int i = 0; i < gorunenKitaplar.size(); i++) {
            listeModeli.addElement(listeSatiri(gorunenKitaplar.get(i)));
        }
        if (eskiSira >= 0 && eskiSira < listeModeli.size()) {
            liste.setSelectedIndex(eskiSira);
        }

        istatistikEtiketi.setText("Toplam kitap: " + kutuphane.kitapSayisi()
                + "   |   Biten kitap: " + kutuphane.bitenKitapSayisi()
                + "   |   Toplam okunan sayfa: " + kutuphane.toplamOkunanSayfa()
                + "   |   En çok okunan tür: " + kutuphane.enCokOkunanTur());
        if (kutuphane.getYillikHedef() == 0) {
            hedefEtiketi.setText("Yıllık hedef: henüz belirlenmedi");
        } else {
            hedefEtiketi.setText("Yıllık hedef: " + kutuphane.getYillikHedef()
                    + " kitap   |   Biten: " + kutuphane.bitenKitapSayisi()
                    + "   |   Hedefin %" + kutuphane.hedefYuzdesi() + "'i tamamlandı");
        }
        ilerlemeCubugu.setValue(Math.min(100, kutuphane.hedefYuzdesi()));
        kutuphane.dosyayaKaydet(dosyaAdi);
    }

    public void goster() {
        pencere.setVisible(true);
    }

    public static void main(String[] args) {
        KitapUygulamasi uygulama = new KitapUygulamasi();
        uygulama.goster();
    }
}
