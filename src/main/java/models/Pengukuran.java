package models;

/**
 * PILAR PBO: ENCAPSULATION
 * Class Pengukuran menyimpan data pengukuran fisik balita setiap posyandu.
 * Diisi oleh Kader, dibaca oleh Bidan untuk menentukan status gizi.
 */
public class Pengukuran {

    private String idPengukuran;
    private String tglPengukuran;
    private String nikAnak;
    private String namaAnak;
    private String umur;
    private String beratBadan;    // kg
    private String tinggiBadan;   // cm
    private String lingkarKepala; // cm
    private String nikKader;
    private String namaKader;

    public Pengukuran(String idPengukuran, String tglPengukuran,
                      String nikAnak, String namaAnak, String umur,
                      String beratBadan, String tinggiBadan, String lingkarKepala,
                      String nikKader, String namaKader) {
        this.idPengukuran   = idPengukuran;
        this.tglPengukuran  = tglPengukuran;
        this.nikAnak        = nikAnak;
        this.namaAnak       = namaAnak;
        this.umur           = umur;
        this.beratBadan     = beratBadan;
        this.tinggiBadan    = tinggiBadan;
        this.lingkarKepala  = lingkarKepala;
        this.nikKader       = nikKader;
        this.namaKader      = namaKader;
    }

    // Getter
    public String getIdPengukuran()   { return idPengukuran; }
    public String getTglPengukuran()  { return tglPengukuran; }
    public String getNikAnak()        { return nikAnak; }
    public String getNamaAnak()       { return namaAnak; }
    public String getUmur()           { return umur; }
    public String getBeratBadan()     { return beratBadan; }
    public String getTinggiBadan()    { return tinggiBadan; }
    public String getLingkarKepala()  { return lingkarKepala; }
    public String getNikKader()       { return nikKader; }
    public String getNamaKader()      { return namaKader; }
}
