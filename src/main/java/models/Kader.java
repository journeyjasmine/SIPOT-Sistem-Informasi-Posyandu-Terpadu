package models;

/**
 * PILAR PBO: INHERITANCE
 * Kader extends Person → mewarisi id, nama, jenisKelamin, alamat, telepon.
 * Menambahkan atribut khusus kader: nikKader, tglLahir, jabatan.
 */
public class Kader extends Person {

    private String nikKader;   // NIK 16 digit
    private String tglLahir;
    private String jabatan;    // Ketua | Sekretaris | Bendahara | Anggota

    public Kader(int id, String nikKader, String nama, String tglLahir,
                 String jenisKelamin, String jabatan, String alamat, String telepon) {
        // Memanggil constructor superclass (Person)
        super(id, nama, jenisKelamin, alamat, telepon);
        this.nikKader = nikKader;
        this.tglLahir = tglLahir;
        this.jabatan  = jabatan;
    }

    // Getter khusus Kader
    public String getNikKader()  { return nikKader; }
    public String getTglLahir()  { return tglLahir; }
    public String getJabatan()   { return jabatan; }

    // Setter khusus Kader
    public void setNikKader(String nikKader) { this.nikKader = nikKader; }
    public void setTglLahir(String tglLahir) { this.tglLahir = tglLahir; }
    public void setJabatan(String jabatan)   { this.jabatan = jabatan; }

    /**
     * PILAR PBO: POLYMORPHISM - override method abstract dari Person
     */
    @Override
    public String getRoleInfo() {
        return "Kader Posyandu - " + getJabatan();
    }
}
