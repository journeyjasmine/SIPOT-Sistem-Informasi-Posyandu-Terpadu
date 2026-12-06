package models;

/**
 * PILAR PBO: ENCAPSULATION
 * Class Imunisasi menyimpan riwayat imunisasi, vitamin, dan obat balita.
 * Diisi oleh Kader, dapat dilihat Bidan dan Orang Tua.
 */
public class Imunisasi {

    private String idImunisasi;
    private String tglImunisasi;
    private String nikAnak;
    private String namaAnak;
    private String umur;
    private String jenisImunisasi;
    private String jenisVitamin;
    private String jenisObat;
    private String nikKader;
    private String namaKader;

    public Imunisasi(String idImunisasi, String tglImunisasi,
                     String nikAnak, String namaAnak, String umur,
                     String jenisImunisasi, String jenisVitamin, String jenisObat,
                     String nikKader, String namaKader) {
        this.idImunisasi   = idImunisasi;
        this.tglImunisasi  = tglImunisasi;
        this.nikAnak       = nikAnak;
        this.namaAnak      = namaAnak;
        this.umur          = umur;
        this.jenisImunisasi = jenisImunisasi;
        this.jenisVitamin  = jenisVitamin;
        this.jenisObat     = jenisObat;
        this.nikKader      = nikKader;
        this.namaKader     = namaKader;
    }

    // Getter
    public String getIdImunisasi()    { return idImunisasi; }
    public String getTglImunisasi()   { return tglImunisasi; }
    public String getNikAnak()        { return nikAnak; }
    public String getNamaAnak()       { return namaAnak; }
    public String getUmur()           { return umur; }
    public String getJenisImunisasi() { return jenisImunisasi; }
    public String getJenisVitamin()   { return jenisVitamin; }
    public String getJenisObat()      { return jenisObat; }
    public String getNikKader()       { return nikKader; }
    public String getNamaKader()      { return namaKader; }
}
