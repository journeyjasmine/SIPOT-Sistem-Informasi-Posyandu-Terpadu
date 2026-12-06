package models;

/**
 * PILAR PBO: INHERITANCE + ENCAPSULATION
 * Class abstract Person adalah induk (superclass) dari Kader, Bidan, Balita.
 * Menyimpan atribut umum yang dimiliki semua "orang" dalam sistem SIPOT.
 */
public abstract class Person {

    // Atribut private → ENCAPSULATION (hanya bisa diakses via getter/setter)
    private int id;
    private String nama;
    private String jenisKelamin;
    private String alamat;
    private String telepon;

    // Constructor superclass
    public Person(int id, String nama, String jenisKelamin, String alamat, String telepon) {
        this.id = id;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.telepon = telepon;
    }

    // Getter (ENCAPSULATION)
    public int getId()               { return id; }
    public String getNama()          { return nama; }
    public String getJenisKelamin()  { return jenisKelamin; }
    public String getAlamat()        { return alamat; }
    public String getTelepon()       { return telepon; }

    // Setter
    public void setId(int id)                   { this.id = id; }
    public void setNama(String nama)            { this.nama = nama; }
    public void setJenisKelamin(String jk)      { this.jenisKelamin = jk; }
    public void setAlamat(String alamat)        { this.alamat = alamat; }
    public void setTelepon(String telepon)      { this.telepon = telepon; }

    /**
     * PILAR PBO: POLYMORPHISM (abstract method)
     * Setiap subclass WAJIB mengimplementasikan getRoleInfo() sesuai konteksnya.
     */
    public abstract String getRoleInfo();
}
