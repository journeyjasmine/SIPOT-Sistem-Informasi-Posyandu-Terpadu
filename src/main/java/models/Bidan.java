package models;

/**
 * PILAR PBO: INHERITANCE
 * Bidan extends Person → mewarisi id, nama, jenisKelamin, alamat, telepon.
 * Menambahkan atribut khusus bidan: nikBidan, tglLahir, noBidan (No. STR).
 */
public class Bidan extends Person {

    private String nikBidan;   // NIK 16 digit
    private String tglLahir;
    private String noBidan;    // Nomor STR / SIP Bidan

    public Bidan(int id, String nikBidan, String nama, String tglLahir,
                 String jenisKelamin, String noBidan, String alamat, String telepon) {
        // Memanggil constructor superclass (Person)
        super(id, nama, jenisKelamin, alamat, telepon);
        this.nikBidan = nikBidan;
        this.tglLahir = tglLahir;
        this.noBidan  = noBidan;
    }

    // Getter khusus Bidan
    public String getNikBidan()  { return nikBidan; }
    public String getTglLahir()  { return tglLahir; }
    public String getNoBidan()   { return noBidan; }

    // Setter khusus Bidan
    public void setNikBidan(String nikBidan)  { this.nikBidan = nikBidan; }
    public void setTglLahir(String tglLahir)  { this.tglLahir = tglLahir; }
    public void setNoBidan(String noBidan)    { this.noBidan = noBidan; }

    /**
     * PILAR PBO: POLYMORPHISM - override method abstract dari Person
     */
    @Override
    public String getRoleInfo() {
        return "Bidan - " + getNama();
    }
}
