public class Kayit {

    // Kayıt sınıfı değişkenleri
    private int id; // Kayıt id'si
    private String kitapAd; // Kitap adı
    private String kitapYazar; // Kitap yazarı
    private String kisiAdSoyad; // Kitabı teslim alan kişinin adı ve soyadı
    private String telNo; // Kitabı teslim alan kişinin telefon numarası
    public String tarih; // Teslim alınan tarih

    // Kayıt sınıfı yapıcı (constructor) metodu
    public Kayit(int id, String kitapAd, String kitapYazar, String kisiAdSoyad, String telNo, String tarih) {
        this.id = id;
        this.kitapAd = kitapAd;
        this.kitapYazar = kitapYazar;
        this.kisiAdSoyad = kisiAdSoyad;
        this.telNo = telNo;
        this.tarih = tarih;
    }

    // id'yi getiren metot
    public int getId() {
        return id;
    }

    // id'yi ayarlayan metot
    public void setId(int id) {
        this.id = id;
    }

    // Kitap adını getiren metot
    public String getKitapAd() {
        return kitapAd;
    }

    // Kitap adını ayarlayan metot
    public void setKitapAd(String kitapAd) {
        this.kitapAd = kitapAd;
    }

    // Kitap yazarını getiren metot
    public String getKitapYazar() {
        return kitapYazar;
    }

    // Kitap yazarını ayarlayan metot
    public void setKitapYazar(String kitapYazar) {
        this.kitapYazar = kitapYazar;
    }

    // Kişi ad soyadını getiren metot
    public String getKisiAdSoyad() {
        return kisiAdSoyad;
    }

    // Kişi ad soyadını ayarlayan metot
    public void setKisiAdSoyad(String kisiAdSoyad) {
        this.kisiAdSoyad = kisiAdSoyad;
    }

    // Telefon numarasını getiren metot
    public String getTelNo() {
        return telNo;
    }

    // Telefon numarasını ayarlayan metot
    public void setTelNo(String telNo) {
        this.telNo = telNo;
    }

    // Tarihi getiren metot
    public String getTarih() {
        return tarih;
    }

    // Tarihi ayarlayan metot
    public void setTarih(String tarih) {
        this.tarih = tarih;
    }
}
