package models;

/**
 * PILAR PBO: INHERITANCE
 * Balita extends Person → mewarisi id, nama, jenisKelamin, alamat, telepon.
 * Menambahkan atribut khusus balita: NIK, tanggal lahir, data orang tua (Ayah & Ibu),
 * berat lahir, No. KK, serta statusGizi & catatanDiagnosa yang diisi Bidan.
 */
public class Balita extends Person {

    private String nikAnak;       // NIK 16 digit anak
    private String tglLahir;
    private String umur;
    private String beratLahir;

    // NIK dan Nama Ayah dipisah dari Ibu (requirement #8 & #15)
    private String nikAyah;
    private String namaAyah;
    private String nikIbu;
    private String namaIbu;

    private String noKk;

    // Diisi oleh Bidan (requirement #11)
    private String statusGizi;
    private String catatanDiagnosa;

    // Constructor lengkap
    public Balita(int id, String nikAnak, String namaAnak, String tglLahir,
                  String jenisKelamin, String umur, String beratLahir,
                  String nikAyah, String namaAyah,
                  String nikIbu, String namaIbu,
                  String noKk, String alamat, String telepon) {
        // Memanggil constructor superclass (Person)
        super(id, namaAnak, jenisKelamin, alamat, telepon);
        this.nikAnak    = nikAnak;
        this.tglLahir   = tglLahir;
        this.umur       = umur;
        this.beratLahir = beratLahir;
        this.nikAyah    = nikAyah;
        this.namaAyah   = namaAyah;
        this.nikIbu     = nikIbu;
        this.namaIbu    = namaIbu;
        this.noKk       = noKk;
        this.statusGizi       = "-";
        this.catatanDiagnosa  = "-";
    }

    // Constructor kosong (fallback orang tua tanpa data)
    public Balita() {
        super(0, "-", "-", "-", "-");
        this.nikAnak    = "";
        this.tglLahir   = "-";
        this.umur       = "-";
        this.beratLahir = "-";
        this.nikAyah    = "-"; this.namaAyah = "-";
        this.nikIbu     = "-"; this.namaIbu  = "-";
        this.noKk       = "-";
        this.statusGizi       = "-";
        this.catatanDiagnosa  = "-";
    }

    // Getter
    public String getNikAnak()          { return nikAnak; }
    public String getTglLahir()         { return tglLahir; }
    public String getUmur()             { return umur; }
    public String getBeratLahir()       { return beratLahir; }
    public String getNikAyah()          { return nikAyah; }
    public String getNamaAyah()         { return namaAyah; }
    public String getNikIbu()           { return nikIbu; }
    public String getNamaIbu()          { return namaIbu; }
    public String getNoKk()             { return noKk; }
    public String getStatusGizi()       { return statusGizi; }
    public String getCatatanDiagnosa()  { return catatanDiagnosa; }

    // Setter
    public void setNikAnak(String nikAnak)                  { this.nikAnak = nikAnak; }
    public void setTglLahir(String tglLahir)                { this.tglLahir = tglLahir; }
    public void setUmur(String umur)                        { this.umur = umur; }
    public void setBeratLahir(String beratLahir)            { this.beratLahir = beratLahir; }
    public void setNikAyah(String nikAyah)                  { this.nikAyah = nikAyah; }
    public void setNamaAyah(String namaAyah)                { this.namaAyah = namaAyah; }
    public void setNikIbu(String nikIbu)                    { this.nikIbu = nikIbu; }
    public void setNamaIbu(String namaIbu)                  { this.namaIbu = namaIbu; }
    public void setNoKk(String noKk)                        { this.noKk = noKk; }
    public void setStatusGizi(String statusGizi)            { this.statusGizi = statusGizi; }
    public void setCatatanDiagnosa(String catatanDiagnosa)  { this.catatanDiagnosa = catatanDiagnosa; }

    /**
     * PILAR PBO: POLYMORPHISM - override method abstract dari Person
     */
    @Override
    public String getRoleInfo() {
        return "Balita - " + getNama();
    }
}
