package controlers;

import models.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PILAR PBO: ENCAPSULATION
 * DataStore adalah satu-satunya sumber data (in-memory) seluruh aplikasi SIPOT.
 * Semua list bersifat private static, hanya bisa diakses via method publik.
 */
public class DataStore {

    // ========================= STORAGE PRIVATE =========================

    private static List<User>           listUser       = new ArrayList<>();
    private static List<Kader>          listKader      = new ArrayList<>();
    private static List<Bidan>          listBidan      = new ArrayList<>();
    private static List<Balita>         listBalita     = new ArrayList<>();
    private static List<Pengukuran>     listPengukuran = new ArrayList<>();
    private static List<Imunisasi>      listImunisasi  = new ArrayList<>();
    private static List<JadwalPosyandu> listJadwal     = new ArrayList<>();
    // DIHAPUS: private static List<Kematian> listKematian

    private static int idCounter = 100;

    // ========================= INISIALISASI DATA =========================

    static {
        // === DATA USER ===
        listUser.add(new User(1, "Yesi Nurlaelasari", "yesi",  "yesi123",  "admin"));
        listUser.add(new User(2, "Tita Rosmawati",    "tita",  "tita123",  "kader"));
        listUser.add(new User(3, "Gisye Marliana",    "gisye", "gisye123", "bidan"));
        listUser.add(new User(4, "Ehat Rohaeti",      "ehat",  "ehat123",  "orangtua", "3204010101230002"));

        // === DATA KADER ===
        listKader.add(new Kader(1,
            "3204010101800001", "Tita Rosmawati", "1980-11-27", "Perempuan",
            "Sekretaris",
            "Jl. K.H. Muhyidin No. 5 RT 01/02 Kp. Cikaret Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "083824941935"));
        listKader.add(new Kader(2,
            "3204010101850002", "Eli Susilawati", "1985-05-15", "Perempuan",
            "Ketua",
            "Jl. Kenanga No. 3 RT 02/03 Kp. Sukamaju Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "081298765432"));
        listKader.add(new Kader(3,
            "3204010101900003", "Dewi Rahayu", "1990-07-20", "Perempuan",
            "Bendahara",
            "Jl. Melati No. 8 RT 03/04 Kp. Cigintung Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "089876543210"));
        listKader.add(new Kader(4,
            "3204010101880004", "Siti Aminah", "1988-03-12", "Perempuan",
            "Anggota",
            "Jl. Mawar Indah No. 12 RT 04/05 Kp. Cikaret Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "087654321098"));

        // === DATA BIDAN ===
        listBidan.add(new Bidan(1,
            "3204010101750001", "Gisye Marliana", "1975-03-10", "Perempuan",
            "STR-BID-001",
            "Jl. Mawar No. 10 RT 01/02 Kp. Cikareo Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "081311223344"));

        // === DATA BALITA ===
        Balita b1 = new Balita(1,
            "3204010101230001", "Zayn Al-Faris", "2023-01-01", "Laki-laki",
            "2 tahun 5 bulan", "3.2 kg",
            "3204010101900001", "Ahmad Faris",
            "3204012345678901", "Fatimah Azzahra",
            "3204011234567890",
            "Jl. Anggrek No. 7 RT 01/02 Kp. Cikaret Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "081355667788");
        b1.setStatusGizi("Gizi Baik");
        b1.setCatatanDiagnosa("Tumbuh kembang normal sesuai usia. Pertahankan pola makan bergizi dan rutin datang posyandu.");
        listBalita.add(b1);

        Balita b2 = new Balita(2,
            "3204010101230002", "Ayu Lestari", "2023-06-15", "Perempuan",
            "1 tahun 11 bulan", "3.0 kg",
            "3204019876543210", "Dadang Suhendar",
            "3204010101910002", "Ehat Rohaeti",
            "3204019876543210",
            "Jl. Dahlia No. 2 RT 03/04 Kp. Sukamaju Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "081377889900");
        b2.setStatusGizi("Gizi Kurang");
        b2.setCatatanDiagnosa("Perlu pemantauan dan penambahan asupan gizi. Disarankan konsumsi makanan tinggi protein dan kalsium.");
        listBalita.add(b2);

        Balita b3 = new Balita(3,
            "3204010101240003", "Rizky Ramadan", "2024-03-10", "Laki-laki",
            "1 tahun 3 bulan", "3.5 kg",
            "3204015678901234", "Ujang Hermawan",
            "3204016789012345", "Neng Suryani",
            "3204015678901234",
            "Jl. Cempaka No. 5 RT 02/03 Kp. Cigintung Desa Garawangi Kec. Sumberjaya Kab. Majalengka",
            "082211334455");
        b3.setStatusGizi("Gizi Baik");
        b3.setCatatanDiagnosa("Perkembangan sesuai usia. Lanjutkan pemberian ASI dan MPASI bergizi.");
        listBalita.add(b3);

        // === DATA PENGUKURAN ===
        listPengukuran.add(new Pengukuran("PKR001", "2025-01-15",
            "3204010101230001", "Zayn Al-Faris", "2 tahun",
            "10.5", "82", "46", "3204010101800001", "Tita Rosmawati"));
        listPengukuran.add(new Pengukuran("PKR002", "2025-01-15",
            "3204010101230002", "Ayu Lestari", "1 tahun 7 bulan",
            "8.2", "75", "44", "3204010101800001", "Tita Rosmawati"));
        listPengukuran.add(new Pengukuran("PKR003", "2025-03-12",
            "3204010101230001", "Zayn Al-Faris", "2 tahun 2 bulan",
            "11.0", "84", "47", "3204010101800001", "Tita Rosmawati"));
        listPengukuran.add(new Pengukuran("PKR004", "2025-03-12",
            "3204010101240003", "Rizky Ramadan", "1 tahun",
            "9.5", "78", "45", "3204010101850002", "Eli Susilawati"));

        // === DATA IMUNISASI ===
        listImunisasi.add(new Imunisasi("IMN001", "2025-01-10",
            "3204010101230001", "Zayn Al-Faris", "2 tahun",
            "DPT-HB-Hib", "Vitamin A (Dosis Merah)", "-",
            "3204010101800001", "Tita Rosmawati"));
        listImunisasi.add(new Imunisasi("IMN002", "2025-03-12",
            "3204010101230002", "Ayu Lestari", "1 tahun 9 bulan",
            "Campak-Rubella (MR)", "Vitamin A (Dosis Biru)", "-",
            "3204010101800001", "Tita Rosmawati"));

        // === JADWAL POSYANDU ===
        listJadwal.add(new JadwalPosyandu("JDW001", "2025-07-08",
            "Posyandu Bougenville 2",
            "Posyandu rutin bulan Juli 2025. Tersedia imunisasi dan penimbangan. Harap membawa buku KIA.",
            "Yesi Nurlaelasari"));
        listJadwal.add(new JadwalPosyandu("JDW002", "2025-08-12",
            "Balai Desa Garawangi",
            "Posyandu rutin bulan Agustus 2025. Hadir tepat waktu dan bawa buku KIA.",
            "Yesi Nurlaelasari"));
    }

    // ========================= GENERATE ID =========================

    public static synchronized String generateId(String prefix) {
        return prefix + (++idCounter);
    }

    // ========================= USER =========================

    public static User login(String username, String password) {
        for (User u : listUser) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) return u;
        }
        return null;
    }

    public static List<User> getAllUser() { return new ArrayList<>(listUser); }

    public static boolean addUser(User u) {
        for (User x : listUser) {
            if (x.getUsername().equals(u.getUsername())) return false;
        }
        listUser.add(u);
        return true;
    }

    public static boolean updateUser(User u) {
        for (int i = 0; i < listUser.size(); i++) {
            if (listUser.get(i).getId() == u.getId()) { listUser.set(i, u); return true; }
        }
        return false;
    }

    public static boolean deleteUser(int id) {
        for (int i = 0; i < listUser.size(); i++) {
            if (listUser.get(i).getId() == id) { listUser.remove(i); return true; }
        }
        return false;
    }

    // ========================= KADER =========================

    public static List<Kader> getAllKader() { return new ArrayList<>(listKader); }

    public static Kader findKaderByNik(String nik) {
        for (Kader k : listKader) { if (k.getNikKader().equals(nik)) return k; }
        return null;
    }

    public static boolean addKader(Kader k) {
        for (Kader x : listKader) { if (x.getNikKader().equals(k.getNikKader())) return false; }
        listKader.add(k);
        return true;
    }

    public static boolean updateKader(Kader k) {
        for (int i = 0; i < listKader.size(); i++) {
            if (listKader.get(i).getNikKader().equals(k.getNikKader())) {
                listKader.set(i, k); return true;
            }
        }
        return false;
    }

    public static boolean deleteKader(String nik) {
        return listKader.removeIf(k -> k.getNikKader().equals(nik));
    }

    // ========================= BIDAN =========================

    public static List<Bidan> getAllBidan() { return new ArrayList<>(listBidan); }

    public static boolean addBidan(Bidan b) {
        for (Bidan x : listBidan) { if (x.getNikBidan().equals(b.getNikBidan())) return false; }
        listBidan.add(b);
        return true;
    }

    public static boolean updateBidan(Bidan b) {
        for (int i = 0; i < listBidan.size(); i++) {
            if (listBidan.get(i).getNikBidan().equals(b.getNikBidan())) {
                listBidan.set(i, b); return true;
            }
        }
        return false;
    }

    public static boolean deleteBidan(String nik) {
        return listBidan.removeIf(b -> b.getNikBidan().equals(nik));
    }

    // ========================= BALITA =========================

    public static List<Balita> getAllBalita() { return new ArrayList<>(listBalita); }

    public static Balita findBalitaByNik(String nik) {
        for (Balita b : listBalita) { if (b.getNikAnak().equals(nik)) return b; }
        return null;
    }

    public static boolean addBalita(Balita b) {
        for (Balita x : listBalita) { if (x.getNikAnak().equals(b.getNikAnak())) return false; }
        listBalita.add(b);
        return true;
    }

    public static boolean updateBalita(Balita b) {
        for (int i = 0; i < listBalita.size(); i++) {
            if (listBalita.get(i).getNikAnak().equals(b.getNikAnak())) {
                listBalita.set(i, b); return true;
            }
        }
        return false;
    }

    public static boolean deleteBalita(String nik) {
        return listBalita.removeIf(b -> b.getNikAnak().equals(nik));
    }

    public static boolean updateGiziDiagnosa(String nikAnak, String statusGizi, String catatan) {
        for (Balita b : listBalita) {
            if (b.getNikAnak().equals(nikAnak)) {
                b.setStatusGizi(statusGizi);
                b.setCatatanDiagnosa(catatan);
                return true;
            }
        }
        return false;
    }

    // ========================= PENGUKURAN =========================

    public static List<Pengukuran> getAllPengukuran() { return new ArrayList<>(listPengukuran); }

    public static List<Pengukuran> getPengukuranByNik(String nik) {
        List<Pengukuran> result = new ArrayList<>();
        for (Pengukuran p : listPengukuran) {
            if (p.getNikAnak().equals(nik)) result.add(p);
        }
        return result;
    }

    public static boolean addPengukuran(Pengukuran p) {
        listPengukuran.add(p); return true;
    }

    public static boolean deletePengukuran(String id) {
        return listPengukuran.removeIf(p -> p.getIdPengukuran().equals(id));
    }

    // ========================= IMUNISASI =========================

    public static List<Imunisasi> getAllImunisasi() { return new ArrayList<>(listImunisasi); }

    public static List<Imunisasi> getImunisasiByNik(String nik) {
        List<Imunisasi> result = new ArrayList<>();
        for (Imunisasi im : listImunisasi) {
            if (im.getNikAnak().equals(nik)) result.add(im);
        }
        return result;
    }

    public static boolean addImunisasi(Imunisasi im) {
        listImunisasi.add(im); return true;
    }

    public static boolean deleteImunisasi(String id) {
        return listImunisasi.removeIf(im -> im.getIdImunisasi().equals(id));
    }

    // ========================= JADWAL POSYANDU =========================

    public static List<JadwalPosyandu> getAllJadwal() { return new ArrayList<>(listJadwal); }

    public static boolean addJadwal(JadwalPosyandu j) {
        listJadwal.add(j); return true;
    }

    public static boolean deleteJadwal(String id) {
        return listJadwal.removeIf(j -> j.getIdJadwal().equals(id));
    }

    // DIHAPUS: section KEMATIAN (listKematian, getAllKematian, addKematian, deleteKematian)
}