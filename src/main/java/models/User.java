package models;

/**
 * PILAR PBO: ENCAPSULATION
 * Class User menyimpan data akun login pengguna SIPOT.
 * Tidak turunan Person karena akun bisa dibuat tanpa data fisik lengkap.
 */
public class User {

    // Atribut private → ENCAPSULATION
    private int id;
    private String nama;
    private String username;
    private String password;
    private String role;           // admin | kader | bidan | orangtua
    private String nikAnakTerkait; // diisi jika role = orangtua

    public User(int id, String nama, String username, String password, String role) {
        this.id = id;
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.role = role;
        this.nikAnakTerkait = "";
    }

    public User(int id, String nama, String username, String password, String role, String nikAnakTerkait) {
        this(id, nama, username, password, role);
        this.nikAnakTerkait = nikAnakTerkait;
    }

    // Getter
    public int getId()                  { return id; }
    public String getNama()             { return nama; }
    public String getUsername()         { return username; }
    public String getPassword()         { return password; }
    public String getRole()             { return role; }
    public String getNikAnakTerkait()   { return nikAnakTerkait; }

    // Setter
    public void setNama(String nama)                { this.nama = nama; }
    public void setUsername(String username)        { this.username = username; }
    public void setPassword(String password)        { this.password = password; }
    public void setNikAnakTerkait(String nik)       { this.nikAnakTerkait = nik; }

    /**
     * Mengembalikan keterangan peran dalam bahasa Indonesia.
     * PILAR PBO: POLYMORPHISM ringan via switch-case.
     */
    public String getRoleInfo() {
        switch (role) {
            case "admin":     return "Admin Puskesmas";
            case "kader":     return "Kader Posyandu";
            case "bidan":     return "Bidan";
            case "orangtua":  return "Orang Tua";
            default:          return role;
        }
    }
}
