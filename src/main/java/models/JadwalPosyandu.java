package models;

/**
 * PILAR PBO: ENCAPSULATION
 * Class JadwalPosyandu menyimpan jadwal pelaksanaan posyandu.
 * Dibuat oleh Admin, dilihat oleh Orang Tua (requirement #7 & #18).
 */
public class JadwalPosyandu {

    private String idJadwal;
    private String tanggal;
    private String tempat;
    private String keterangan;
    private String dibuat;  // nama user yang membuat

    public JadwalPosyandu(String idJadwal, String tanggal,
                          String tempat, String keterangan, String dibuat) {
        this.idJadwal    = idJadwal;
        this.tanggal     = tanggal;
        this.tempat      = tempat;
        this.keterangan  = keterangan;
        this.dibuat      = dibuat;
    }

    // Getter
    public String getIdJadwal()   { return idJadwal; }
    public String getTanggal()    { return tanggal; }
    public String getTempat()     { return tempat; }
    public String getKeterangan() { return keterangan; }
    public String getDibuat()     { return dibuat; }
}
