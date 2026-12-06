package views;

import controlers.DataStore;
import models.Balita;
import models.Imunisasi;
import models.JadwalPosyandu;
import models.Pengukuran;
import models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * PanelOrangTua: Portal all-in-one untuk Orang Tua.
 * REVISI LAYOUT:
 * - Kolom profil dibagi 3 dengan jarak yang tidak tumpang tindih:
 *   Kiri (0-360), Tengah (370-720), Kanan (730-1140)
 * - Tombol Edit Profil dipindah ke bawah panel profil (tidak tumpang tindih)
 * - Tinggi panel profil diperbesar agar semua elemen muat
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PanelOrangTua extends JPanel {

    private User currentUser;
    private Balita dataBayi;

    private JLabel lblNama, lblNik, lblTgl, lblJK, lblUmur, lblBB, lblKK;
    private JLabel lblNikAyah, lblNamaAyah, lblNikIbu, lblNamaIbu;
    private JLabel lblAlamat, lblTelepon;
    private JLabel lblStatusGizi;
    private JTextArea taCatatanBidan;

    private JTextField eNama, eUmur, eBB, eTelepon;
    private JTextArea  eAlamat;

    private JTabbedPane tabs;
    private DefaultTableModel modelPkr, modelImn, modelJadwal;

    private static final DateTimeFormatter FMT_DISPLAY = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FMT_STORE   = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private String storeToDisplay(String s) {
        if (s == null || s.trim().isEmpty()) return "";
        try { return LocalDate.parse(s.trim(), FMT_STORE).format(FMT_DISPLAY); } catch (Exception e) { return s; }
    }

    public PanelOrangTua(User user) {
        this.currentUser = user;
        setLayout(null);
        setBackground(UIHelper.colorBg);
        UIHelper.setupFormHeader(this, "PORTAL ORANG TUA — " + user.getNama(), "/images/iconbaby.png");

        String nikAnak = user.getNikAnakTerkait();
        dataBayi = (nikAnak != null && !nikAnak.isEmpty()) ? DataStore.findBalitaByNik(nikAnak) : null;

        if (dataBayi == null) {
            buildTidakAdaData();
        } else {
            buildProfilBayi();
            buildTabelTerpadu();
        }
        refresh();
    }

    private void buildTidakAdaData() {
        JLabel lbl = new JLabel(
            "<html><center>Data bayi belum terdaftar atau belum terhubung ke akun Anda.<br><br>"
            + "Hubungi Admin atau Kader untuk mendaftarkan data bayi Anda.</center></html>",
            SwingConstants.CENTER);
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        lbl.setForeground(Color.GRAY);
        lbl.setBounds(100, 150, 1000, 80);
        add(lbl);
    }

    private void buildProfilBayi() {
        // Tinggi profil diperbesar ke 250 agar cukup untuk semua elemen
        JPanel profil = new JPanel(null);
        profil.setBounds(10, 60, 1155, 255);
        profil.setBackground(UIHelper.colorPeach);
        profil.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        JLabel titleProfil = new JLabel("Profil Bayi / Balita", SwingConstants.LEFT);
        titleProfil.setFont(new Font("Arial", Font.BOLD, 14));
        titleProfil.setForeground(new Color(100, 50, 150));
        titleProfil.setBounds(10, 5, 300, 24);
        profil.add(titleProfil);

        // ===== KOLOM KIRI (x: 10 ~ 355) =====
        int lx1 = 10, fx1 = 155, fw1 = 200, vy1 = 35, gap = 26;
        lblNama  = addRow(profil, "Nama Anak",     lx1, fx1, fw1, vy1); vy1 += gap;
        lblNik   = addRow(profil, "NIK Anak",      lx1, fx1, fw1, vy1); vy1 += gap;
        lblTgl   = addRow(profil, "Tanggal Lahir", lx1, fx1, fw1, vy1); vy1 += gap;
        lblJK    = addRow(profil, "Jenis Kelamin", lx1, fx1, fw1, vy1); vy1 += gap;
        lblUmur  = addRow(profil, "Umur",          lx1, fx1, fw1, vy1); vy1 += gap;
        lblBB    = addRow(profil, "Berat Lahir",   lx1, fx1, fw1, vy1); vy1 += gap;
        lblKK    = addRow(profil, "No. KK",        lx1, fx1, fw1, vy1);

        // ===== KOLOM TENGAH (x: 370 ~ 710) =====
        int lx2 = 370, fx2 = 510, fw2 = 195, vy2 = 35;
        lblNikAyah  = addRow(profil, "NIK Ayah",  lx2, fx2, fw2, vy2); vy2 += gap;
        lblNamaAyah = addRow(profil, "Nama Ayah", lx2, fx2, fw2, vy2); vy2 += gap;
        lblNikIbu   = addRow(profil, "NIK Ibu",   lx2, fx2, fw2, vy2); vy2 += gap;
        lblNamaIbu  = addRow(profil, "Nama Ibu",  lx2, fx2, fw2, vy2); vy2 += gap;
        lblTelepon  = addRow(profil, "Telepon",   lx2, fx2, fw2, vy2); vy2 += gap;
        lblAlamat   = addRow(profil, "Alamat",    lx2, fx2, fw2, vy2);

        // ===== KOLOM KANAN (x: 725 ~ 1140) =====
        // Mulai dari x=725 agar tidak bertabrakan dengan kolom tengah (fx2+fw2 = 705)
        int lx3 = 725, vy3 = 35;
        int lw3 = 120; // lebar label
        int vw3 = 280; // lebar value

        JLabel lGizi = new JLabel("Status Gizi :");
        lGizi.setFont(UIHelper.fontBold);
        lGizi.setBounds(lx3, vy3, lw3, 24);
        profil.add(lGizi);

        lblStatusGizi = new JLabel("-");
        lblStatusGizi.setFont(new Font("Arial", Font.BOLD, 14));
        lblStatusGizi.setForeground(new Color(50, 130, 50));
        lblStatusGizi.setBounds(lx3 + lw3 + 5, vy3, vw3, 24);
        profil.add(lblStatusGizi);

        JLabel lCatatan = new JLabel("Catatan Bidan :");
        lCatatan.setFont(UIHelper.fontBold);
        lCatatan.setBounds(lx3, vy3 + 30, lw3 + 20, 24);
        profil.add(lCatatan);

        // Catatan tampil sebagai teks biasa (tanpa latar putih), sama seperti isian profil lainnya
        taCatatanBidan = new JTextArea();
        taCatatanBidan.setEditable(false);
        taCatatanBidan.setFont(UIHelper.fontLabel);
        taCatatanBidan.setForeground(new JLabel().getForeground());
        taCatatanBidan.setOpaque(false);
        taCatatanBidan.setBorder(null);
        taCatatanBidan.setLineWrap(true);
        taCatatanBidan.setWrapStyleWord(true);
        JScrollPane spCatatan = new JScrollPane(taCatatanBidan);
        spCatatan.setOpaque(false);
        spCatatan.getViewport().setOpaque(false);
        spCatatan.setBorder(null);
        // Tinggi catatan dikurangi agar tombol edit muat di bawahnya
        spCatatan.setBounds(lx3, vy3 + 58, 400, 85);
        profil.add(spCatatan);

        // Tombol Edit Profil — tepat di bawah catatan bidan
        JButton btnEdit = new JButton("Edit Profil Bayi");
        btnEdit.setBounds(lx3, vy3 + 150, 180, 32);
        btnEdit.setBackground(new Color(130, 80, 190));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFont(UIHelper.fontBold);
        btnEdit.setFocusPainted(false);
        btnEdit.setOpaque(true);
        btnEdit.setContentAreaFilled(true);
        btnEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEdit.setBorder(BorderFactory.createLineBorder(new Color(100, 50, 160), 1));
        btnEdit.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnEdit.setBackground(new Color(130, 80, 190));
        btnEdit.setForeground(Color.WHITE);
        profil.add(btnEdit);

        add(profil);
        btnEdit.addActionListener(e -> showFormEditProfil());
    }

    private void showFormEditProfil() {
        if (dataBayi == null) return;

        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
            "Edit Profil Bayi: " + dataBayi.getNama(), true);
        dialog.setSize(500, 320);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(null);
        dialog.getContentPane().setBackground(UIHelper.colorPeach);

        addDlgL(dialog, "Nama Anak:",        20, 20);  eNama    = addDlgF(dialog, 160, 20,  280);
        addDlgL(dialog, "Umur:",             20, 55);  eUmur    = addDlgF(dialog, 160, 55,  180);
        addDlgL(dialog, "Berat Lahir (kg):", 20, 90);  eBB      = addDlgF(dialog, 160, 90,  120);
        addDlgL(dialog, "Telepon:",          20, 125); eTelepon = addDlgF(dialog, 160, 125, 280);
        addDlgL(dialog, "Alamat:",           20, 160);
        eAlamat = new JTextArea(dataBayi.getAlamat());
        eAlamat.setFont(UIHelper.fontLabel); eAlamat.setLineWrap(true);
        JScrollPane sp = new JScrollPane(eAlamat);
        sp.setBounds(160, 160, 310, 65); dialog.add(sp);

        eNama.setText(dataBayi.getNama());
        eUmur.setText(dataBayi.getUmur());
        eBB.setText(dataBayi.getBeratLahir());
        eTelepon.setText(dataBayi.getTelepon());

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(130, 240, 120, 35);
        btnSimpan.setBackground(new Color(130, 80, 190));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFont(UIHelper.fontBold);
        btnSimpan.setFocusPainted(false);
        btnSimpan.setOpaque(true);
        btnSimpan.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnSimpan.setBackground(new Color(130, 80, 190));
        btnSimpan.setForeground(Color.WHITE);
        dialog.add(btnSimpan);

        JButton btnBatal = new JButton("Batal");
        btnBatal.setBounds(270, 240, 100, 35);
        btnBatal.setBackground(new Color(210, 70, 70));
        btnBatal.setForeground(Color.WHITE);
        btnBatal.setFont(UIHelper.fontBold);
        btnBatal.setFocusPainted(false);
        btnBatal.setOpaque(true);
        btnBatal.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnBatal.setBackground(new Color(210, 70, 70));
        btnBatal.setForeground(Color.WHITE);
        dialog.add(btnBatal);

        btnBatal.addActionListener(e -> dialog.dispose());
        btnSimpan.addActionListener(e -> {
            dataBayi.setNama(eNama.getText().trim());
            dataBayi.setUmur(eUmur.getText().trim());
            dataBayi.setBeratLahir(eBB.getText().trim());
            dataBayi.setTelepon(eTelepon.getText().trim());
            dataBayi.setAlamat(eAlamat.getText().trim());
            boolean ok = DataStore.updateBalita(dataBayi);
            if (ok) {
                dataBayi = DataStore.findBalitaByNik(dataBayi.getNikAnak());
                refresh();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Profil bayi berhasil diperbarui!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan profil.");
            }
        });

        dialog.setVisible(true);
    }

    private void buildTabelTerpadu() {
        JLabel title = new JLabel("Riwayat & Informasi Lengkap", SwingConstants.LEFT);
        title.setFont(new Font("Arial", Font.BOLD, 13));
        title.setForeground(new Color(100, 50, 150));
        // Sesuaikan posisi Y dengan tinggi profil baru (60 + 255 + 5 = 320)
        title.setBounds(15, 322, 400, 22);
        add(title);

        tabs = new JTabbedPane();
        tabs.setFont(UIHelper.fontBold);
        // Sesuaikan posisi Y tabel (322 + 24 = 346)
        tabs.setBounds(10, 346, 1155, 255);
        add(tabs);

        // Tab: Riwayat Pengukuran
        JPanel tPkr = new JPanel(new BorderLayout());
        tPkr.setBackground(UIHelper.colorBg);
        String[] colsPkr = {"Tgl Pengukuran", "Umur", "Berat Badan (kg)", "Tinggi Badan (cm)", "Lingkar Kepala (cm)", "Petugas"};
        modelPkr = new DefaultTableModel(colsPkr, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblPkr = new JTable(modelPkr);
        styleTable(tblPkr);
        tPkr.add(new JScrollPane(tblPkr), BorderLayout.CENTER);
        tabs.addTab("Riwayat Pengukuran", tPkr);

        // Tab: Riwayat Imunisasi
        JPanel tImn = new JPanel(new BorderLayout());
        tImn.setBackground(UIHelper.colorBg);
        String[] colsImn = {"Tgl Imunisasi", "Umur", "Jenis Imunisasi", "Vitamin", "Obat", "Petugas"};
        modelImn = new DefaultTableModel(colsImn, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblImn = new JTable(modelImn);
        styleTable(tblImn);
        tImn.add(new JScrollPane(tblImn), BorderLayout.CENTER);
        tabs.addTab("Riwayat Imunisasi", tImn);

        // Tab: Jadwal Posyandu
        JPanel tJdw = new JPanel(new BorderLayout());
        tJdw.setBackground(UIHelper.colorBg);
        String[] colsJdw = {"Tanggal", "Tempat", "Keterangan", "Dibuat Oleh"};
        modelJadwal = new DefaultTableModel(colsJdw, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblJdw = new JTable(modelJadwal);
        styleTable(tblJdw);
        tblJdw.getColumnModel().getColumn(2).setPreferredWidth(360);
        tJdw.add(new JScrollPane(tblJdw), BorderLayout.CENTER);
        tabs.addTab("Jadwal Posyandu", tJdw);
    }

    private void styleTable(JTable t) {
        t.setFont(UIHelper.fontLabel);
        t.getTableHeader().setFont(UIHelper.fontBold);
        t.setRowHeight(24);
        t.setSelectionBackground(UIHelper.colorPurpleLight);
    }

    public void refresh() {
        if (dataBayi == null) return;

        Balita updated = DataStore.findBalitaByNik(dataBayi.getNikAnak());
        if (updated != null) dataBayi = updated;

        set(lblNama,     dataBayi.getNama());
        set(lblNik,      dataBayi.getNikAnak());
        // Konversi tanggal lahir dari yyyy-MM-dd ke dd-MM-yyyy untuk tampilan
        String tglRaw = dataBayi.getTglLahir();
        String tglTampil = tglRaw;
        try {
            java.time.LocalDate d = java.time.LocalDate.parse(tglRaw,
                java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            tglTampil = d.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        } catch (Exception ignored) {}
        set(lblTgl, tglTampil);
        set(lblJK,       dataBayi.getJenisKelamin());
        set(lblUmur,     dataBayi.getUmur());
        set(lblBB,       dataBayi.getBeratLahir());
        set(lblKK,       dataBayi.getNoKk());
        set(lblNikAyah,  dataBayi.getNikAyah());
        set(lblNamaAyah, dataBayi.getNamaAyah());
        set(lblNikIbu,   dataBayi.getNikIbu());
        set(lblNamaIbu,  dataBayi.getNamaIbu());
        set(lblTelepon,  dataBayi.getTelepon());
        set(lblAlamat,   dataBayi.getAlamat());

        if (lblStatusGizi != null) {
            String sg = dataBayi.getStatusGizi();
            lblStatusGizi.setText(sg);
            switch (sg) {
                case "Gizi Baik":   lblStatusGizi.setForeground(new Color(30,  140, 30));  break;
                case "Gizi Kurang": lblStatusGizi.setForeground(new Color(200, 120, 0));   break;
                case "Gizi Buruk":  lblStatusGizi.setForeground(new Color(200, 0,   0));   break;
                case "Obesitas":    lblStatusGizi.setForeground(new Color(160, 0,   160)); break;
                default:            lblStatusGizi.setForeground(Color.DARK_GRAY);          break;
            }
        }
        if (taCatatanBidan != null) {
            String c = dataBayi.getCatatanDiagnosa();
            taCatatanBidan.setText(c.equals("-") ? "" : c);
        }

        if (modelPkr != null) {
            modelPkr.setRowCount(0);
            for (Pengukuran p : DataStore.getPengukuranByNik(dataBayi.getNikAnak())) {
                modelPkr.addRow(new Object[]{
                    storeToDisplay(p.getTglPengukuran()), p.getUmur(),
                    p.getBeratBadan() + " kg", p.getTinggiBadan() + " cm",
                    p.getLingkarKepala() + " cm", p.getNamaKader()
                });
            }
        }
        if (modelImn != null) {
            modelImn.setRowCount(0);
            for (Imunisasi im : DataStore.getImunisasiByNik(dataBayi.getNikAnak())) {
                modelImn.addRow(new Object[]{
                    storeToDisplay(im.getTglImunisasi()), im.getUmur(),
                    im.getJenisImunisasi(), im.getJenisVitamin(),
                    im.getJenisObat(), im.getNamaKader()
                });
            }
        }
        if (modelJadwal != null) {
            modelJadwal.setRowCount(0);
            for (JadwalPosyandu j : DataStore.getAllJadwal()) {
                modelJadwal.addRow(new Object[]{
                    storeToDisplay(j.getTanggal()), j.getTempat(), j.getKeterangan(), j.getDibuat()
                });
            }
        }
    }

    public void showTab(int index) { refresh(); }

    // =================== HELPER ===================
    /**
     * addRow dengan parameter lebar label (lw) dan lebar value (fw) eksplisit.
     */
    private JLabel addRow(JPanel p, String label, int lx, int fx, int fw, int y) {
        JLabel lbl = new JLabel(label + ":");
        lbl.setBounds(lx, y, fx - lx - 5, 22);
        lbl.setFont(UIHelper.fontBold);
        p.add(lbl);
        JLabel val = new JLabel("-");
        val.setBounds(fx, y, fw, 22);
        val.setFont(UIHelper.fontLabel);
        p.add(val);
        return val;
    }

    private void set(JLabel lbl, String val) {
        if (lbl != null) lbl.setText(val != null && !val.isEmpty() ? val : "-");
    }

    private void addDlgL(JDialog d, String t, int x, int y) {
        JLabel l = new JLabel(t); l.setBounds(x, y, 135, 28); l.setFont(UIHelper.fontLabel); d.add(l);
    }
    private JTextField addDlgF(JDialog d, int x, int y, int w) {
        JTextField tf = new JTextField(); tf.setBounds(x, y, w, 28); tf.setFont(UIHelper.fontLabel); d.add(tf); return tf;
    }
}