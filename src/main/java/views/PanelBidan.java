package views;

import controlers.DataStore;
import models.Bidan;
import models.User;
import models.Balita;
import models.Imunisasi;
import models.Pengukuran;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelBidan extends JPanel {

    private boolean isAdmin;

    // ── Field MODE ADMIN ──────────────────────────────────────────
    private DefaultTableModel tblModelAdmin;
    private JTable tblAdmin;
    private JTextField tNik, tNama, tTglLahir, tNoBidan, tTelepon;
    private JTextArea  tAlamat;
    private JComboBox<String> cboJK;

    // ── Field MODE BIDAN ──────────────────────────────────────────
    private JTabbedPane tabs;
    private JComboBox<String> cboBalita;
    private JComboBox<String> cboStatusGizi;
    private JTextArea taCatatan;
    private List<Balita> listBalita;

    private static final DateTimeFormatter FMT_DISPLAY = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FMT_STORE   = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private String displayToStore(String s) {
        if (s == null || s.trim().isEmpty()) return "";
        try { return LocalDate.parse(s.trim(), FMT_DISPLAY).format(FMT_STORE); } catch (Exception e) { return null; }
    }

    private String storeToDisplay(String s) {
        if (s == null || s.trim().isEmpty()) return "";
        try { return LocalDate.parse(s.trim(), FMT_STORE).format(FMT_DISPLAY); } catch (Exception e) { return s; }
    }

    // ── Constructor ───────────────────────────────────────────────
    public PanelBidan(boolean isAdmin) {
        this.isAdmin = isAdmin;
        setLayout(null);
        setBackground(UIHelper.colorBg);
        if (isAdmin) {
            UIHelper.setupFormHeader(this, "DATA BIDAN", "/images/personicon.png");
            buildFormAdmin();
            buildTableAdmin();
        } else {
            UIHelper.setupFormHeader(this, "PANEL BIDAN — Status Gizi & Diagnosa", "/images/personicon.png");
            buildPanelBidan();
        }
        loadData();
    }

    // ═════════════════════════════════════════════════════════════
    //  MODE ADMIN — tabel saja, tanpa form input
    // ═════════════════════════════════════════════════════════════

    private void buildFormAdmin() {
        JPanel form = new JPanel(null);
        form.setBounds(10, 60, 1155, 190);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight), "Form Input Bidan"));

        int lx1 = 15, fx1 = 165, fw1 = 185, lx2 = 390, fx2 = 530, fw2 = 185;

        addL(form, "NIK Bidan (16 digit):", lx1, 25);  tNik      = addF(form, fx1, 25,  fw1);
        addL(form, "Nama Bidan:",           lx1, 58);  tNama     = addF(form, fx1, 58,  fw1);
        addL(form, "Tgl Lahir:",            lx1, 91);  tTglLahir = addF(form, fx1, 91,  fw1);
        pasangAutoFormat(tTglLahir);
        addL(form, "Telepon:",              lx1, 124); tTelepon  = addF(form, fx1, 124, fw1);

        addL(form, "Jenis Kelamin:", lx2, 25);
        cboJK = new JComboBox<>(new String[]{"Perempuan", "Laki-laki"});
        cboJK.setBounds(fx2, 25, fw2, 25); form.add(cboJK);

        addL(form, "No. STR:", lx2, 58);
        tNoBidan = addF(form, fx2, 58, fw2);

        addL(form, "Alamat Lengkap:", lx2, 91);
        tAlamat = new JTextArea();
        form.add(UIHelper.createAlamatArea(tAlamat, fx2, 91, 400, 65));

        JButton btnSimpan   = UIHelper.createActionButton("SIMPAN");
        JButton btnEdit     = UIHelper.createActionButton("EDIT");
        JButton btnHapus    = UIHelper.createActionButton("HAPUS");
        JButton btnBuatAkun = UIHelper.createActionButton("BUAT AKUN");
        btnSimpan.setBounds(955, 22, 130, 32);   form.add(btnSimpan);
        btnEdit.setBounds(955, 62, 130, 32);     form.add(btnEdit);
        btnHapus.setBounds(955, 102, 130, 32);   form.add(btnHapus);
        btnBuatAkun.setBounds(955, 142, 130, 32); form.add(btnBuatAkun);
        add(form);

        btnSimpan.addActionListener(e   -> simpanBidan());
        btnEdit.addActionListener(e     -> editBidan());
        btnHapus.addActionListener(e    -> hapusBidan());
        btnBuatAkun.addActionListener(e -> buatAkunBidan());
    }

    private void buildTableAdmin() {
        String[] cols = {"NIK Bidan", "Nama", "Tgl Lahir", "Jenis Kelamin", "No. STR", "Alamat", "Telepon"};
        tblModelAdmin = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tblAdmin = new JTable(tblModelAdmin);
        tblAdmin.setFont(UIHelper.fontLabel);
        tblAdmin.getTableHeader().setFont(UIHelper.fontBold);
        tblAdmin.setRowHeight(22);
        tblAdmin.setSelectionBackground(UIHelper.colorPurpleLight);
        tblAdmin.getColumnModel().getColumn(5).setPreferredWidth(320);

        JScrollPane scroll = new JScrollPane(tblAdmin);
        scroll.setBounds(10, 258, 1155, 345);
        add(scroll);

        // Klik baris tabel -> isi form (untuk Edit / Hapus / Buat Akun)
        tblAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = tblAdmin.getSelectedRow();
                if (row >= 0) isiFormDariTabel(row);
            }
        });
    }

    private void isiFormDariTabel(int row) {
        tNik.setText(String.valueOf(tblModelAdmin.getValueAt(row, 0)));
        tNama.setText(String.valueOf(tblModelAdmin.getValueAt(row, 1)));
        tTglLahir.setText(String.valueOf(tblModelAdmin.getValueAt(row, 2)));
        cboJK.setSelectedItem(tblModelAdmin.getValueAt(row, 3));
        tNoBidan.setText(String.valueOf(tblModelAdmin.getValueAt(row, 4)));
        tAlamat.setText(String.valueOf(tblModelAdmin.getValueAt(row, 5)));
        tTelepon.setText(String.valueOf(tblModelAdmin.getValueAt(row, 6)));
    }

    /** Membaca form menjadi objek Bidan; null jika input tidak valid (pesan sudah ditampilkan). */
    private Bidan bacaForm() {
        String nik = tNik.getText().trim();
        if (nik.isEmpty() || tNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIK dan Nama wajib diisi!"); return null;
        }
        if (!UIHelper.validasiNIK(nik)) { UIHelper.showNIKWarning(this, "NIK Bidan", nik); return null; }

        String tglStore = "";
        String tglDisplay = tTglLahir.getText().trim();
        if (!tglDisplay.isEmpty()) {
            tglStore = displayToStore(tglDisplay);
            if (tglStore == null) {
                JOptionPane.showMessageDialog(this,
                    "Format Tanggal Lahir tidak sesuai!\nFormat: dd-MM-yyyy\nContoh: 15-03-1990",
                    "Format Salah", JOptionPane.WARNING_MESSAGE);
                return null;
            }
        }
        return new Bidan(0, nik, tNama.getText().trim(), tglStore,
            (String) cboJK.getSelectedItem(), tNoBidan.getText().trim(),
            tAlamat.getText().trim(), tTelepon.getText().trim());
    }

    private boolean nikSudahAda(String nik) {
        for (Bidan b : DataStore.getAllBidan()) if (b.getNikBidan().equals(nik)) return true;
        return false;
    }

    private void simpanBidan() {
        Bidan b = bacaForm();
        if (b == null) return;
        if (nikSudahAda(b.getNikBidan())) {
            JOptionPane.showMessageDialog(this,
                "NIK sudah terdaftar. Gunakan tombol EDIT untuk mengubah data bidan.");
            return;
        }
        boolean ok = DataStore.addBidan(b);
        JOptionPane.showMessageDialog(this, ok ? "Data bidan berhasil disimpan!" : "Gagal menyimpan data.");
        if (ok) { loadData(); kosongkanForm(); }
    }

    private void editBidan() {
        if (tblAdmin.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data bidan dari tabel yang akan diedit!"); return;
        }
        Bidan b = bacaForm();
        if (b == null) return;
        String nikAsal = String.valueOf(tblModelAdmin.getValueAt(tblAdmin.getSelectedRow(), 0));
        if (!nikAsal.equals(b.getNikBidan())) {
            JOptionPane.showMessageDialog(this,
                "NIK tidak boleh diubah saat Edit.\nHapus data lalu simpan ulang jika NIK salah.");
            return;
        }
        boolean ok = DataStore.updateBidan(b);
        JOptionPane.showMessageDialog(this, ok ? "Data bidan berhasil diperbarui!" : "Gagal memperbarui data.");
        if (ok) { loadData(); kosongkanForm(); }
    }

    private void hapusBidan() {
        int row = tblAdmin.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data bidan dari tabel!"); return; }
        int conf = JOptionPane.showConfirmDialog(this, "Hapus data bidan ini?", "Konfirmasi",
            JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            DataStore.deleteBidan(String.valueOf(tblModelAdmin.getValueAt(row, 0)));
            loadData(); kosongkanForm();
        }
    }

    private void buatAkunBidan() {
        String nama = tNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Isi data bidan terlebih dahulu atau pilih dari tabel!"); return;
        }
        JPanel p = new JPanel(new GridLayout(3, 2, 5, 5));
        p.add(new JLabel("Nama Bidan:")); p.add(new JLabel(nama));
        JTextField     txtUsr = new JTextField();
        JPasswordField txtPwd = new JPasswordField();
        p.add(new JLabel("Username:")); p.add(txtUsr);
        p.add(new JLabel("Password:")); p.add(txtPwd);
        int res = JOptionPane.showConfirmDialog(this, p, "Buat Akun Bidan: " + nama,
            JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            String usr = txtUsr.getText().trim();
            String pwd = new String(txtPwd.getPassword()).trim();
            if (usr.isEmpty() || pwd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username dan password tidak boleh kosong!"); return;
            }
            User u = new User(DataStore.getAllUser().size() + 1, nama, usr, pwd, "bidan");
            boolean ok = DataStore.addUser(u);
            JOptionPane.showMessageDialog(this,
                ok ? "Akun bidan berhasil dibuat!\nUsername: " + usr + "\nPassword: " + pwd
                   : "Username sudah digunakan, coba yang lain.");
        }
    }

    /** Pengosongan form otomatis setelah simpan/edit/hapus (bukan tombol). */
    private void kosongkanForm() {
        tNik.setText(""); tNama.setText(""); tTglLahir.setText(""); tTelepon.setText("");
        tNoBidan.setText(""); tAlamat.setText(""); cboJK.setSelectedIndex(0);
        tblAdmin.clearSelection();
    }

    private void pasangAutoFormat(JTextField tf) {
        tf.setToolTipText("Format: dd-MM-yyyy  contoh: 15-03-1990");
        tf.getDocument().addDocumentListener(new DocumentListener() {
            private boolean busy = false;
            public void insertUpdate(DocumentEvent e) { fmt(); }
            public void removeUpdate(DocumentEvent e) {}
            public void changedUpdate(DocumentEvent e) {}
            private void fmt() {
                if (busy) return;
                SwingUtilities.invokeLater(() -> {
                    if (busy) return; busy = true;
                    try {
                        String raw = tf.getText();
                        String digits = raw.replaceAll("[^\\d]", "");
                        if (digits.length() > 8) digits = digits.substring(0, 8);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < digits.length(); i++) {
                            if (i == 2 || i == 4) sb.append('-');
                            sb.append(digits.charAt(i));
                        }
                        String result = sb.toString();
                        if (!result.equals(raw)) { tf.setText(result); tf.setCaretPosition(result.length()); }
                    } finally { busy = false; }
                });
            }
        });
    }

    // ═════════════════════════════════════════════════════════════
    //  MODE BIDAN
    // ═════════════════════════════════════════════════════════════

    private void buildPanelBidan() {
        tabs = new JTabbedPane();
        tabs.setFont(UIHelper.fontBold);
        tabs.setBounds(10, 60, 1155, 545);
        add(tabs);

        JPanel tabGizi = new JPanel(null);
        tabGizi.setBackground(UIHelper.colorBg);
        buildTabGizi(tabGizi);
        tabs.addTab("Status Gizi & Diagnosa", tabGizi);

        // DIHAPUS: tab "⚖ Riwayat Pengukuran" dan tab "💉 Riwayat Imunisasi"
        // Kedua riwayat kini tampil di dalam buildTabGizi, difilter per balita
    }

    private void buildTabGizi(JPanel panel) {
        // ── Form input status gizi ────────────────────────────────
        JPanel form = new JPanel(null);
        form.setBounds(5, 5, 1140, 185);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight),
            "Isi Status Gizi & Catatan Diagnosa"));

        addL(form, "Pilih Bayi/Balita:", 20, 25);
        cboBalita = new JComboBox<>();
        cboBalita.setBounds(170, 25, 340, 25); form.add(cboBalita);

        addL(form, "Status Gizi:", 20, 62);
        cboStatusGizi = new JComboBox<>(new String[]{
            "Gizi Baik", "Gizi Kurang", "Gizi Buruk", "Obesitas", "Resiko Gizi Lebih"});
        cboStatusGizi.setBounds(170, 62, 220, 25); form.add(cboStatusGizi);

        addL(form, "Catatan Diagnosa:", 20, 100);
        taCatatan = new JTextArea(3, 20);
        taCatatan.setFont(UIHelper.fontLabel);
        taCatatan.setLineWrap(true);
        taCatatan.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(taCatatan);
        sp.setBounds(170, 100, 650, 68); form.add(sp);

        JButton btnSimpan = UIHelper.createActionButton("SIMPAN STATUS GIZI");
        btnSimpan.setBounds(855, 78, 240, 38); form.add(btnSimpan);
        panel.add(form);

        // ── BARU: Label + tabel Riwayat Pengukuran (difilter per balita) ──
        JLabel lblPkr = new JLabel("Riwayat Pengukuran dari Kader");
        lblPkr.setFont(UIHelper.fontBold);
        lblPkr.setForeground(new Color(60, 30, 120));
        lblPkr.setBackground(UIHelper.colorPurpleLight);
        lblPkr.setOpaque(true);
        lblPkr.setBounds(5, 195, 560, 24);
        panel.add(lblPkr);

        String[] colsPkr = {"Tgl Pengukuran", "NIK Anak", "Nama Anak", "Umur",
                             "Berat Badan", "Tinggi Badan", "Lingkar Kepala", "Petugas Kader"};
        DefaultTableModel modelPkr = new DefaultTableModel(colsPkr, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblPkr = new JTable(modelPkr);
        tblPkr.setFont(UIHelper.fontLabel);
        tblPkr.getTableHeader().setFont(UIHelper.fontBold);
        tblPkr.setRowHeight(22);
        tblPkr.setSelectionBackground(UIHelper.colorPurpleLight);
        panel.add(new JScrollPane(tblPkr), null);
        JScrollPane scrollPkr = new JScrollPane(tblPkr);
        scrollPkr.setBounds(5, 222, 1135, 148);
        panel.add(scrollPkr);

        // ── BARU: Label + tabel Riwayat Imunisasi (difilter per balita) ──
        JLabel lblImn = new JLabel("Riwayat Imunisasi dari Kader");
        lblImn.setFont(UIHelper.fontBold);
        lblImn.setForeground(new Color(60, 30, 120));
        lblImn.setBackground(UIHelper.colorPurpleLight);
        lblImn.setOpaque(true);
        lblImn.setBounds(5, 376, 560, 24);
        panel.add(lblImn);

        String[] colsImn = {"Tgl Imunisasi", "NIK Anak", "Nama Anak", "Umur",
                             "Jenis Imunisasi", "Vitamin", "Obat", "Petugas Kader"};
        DefaultTableModel modelImn = new DefaultTableModel(colsImn, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblImn = new JTable(modelImn);
        tblImn.setFont(UIHelper.fontLabel);
        tblImn.getTableHeader().setFont(UIHelper.fontBold);
        tblImn.setRowHeight(22);
        tblImn.setSelectionBackground(UIHelper.colorPurpleLight);
        JScrollPane scrollImn = new JScrollPane(tblImn);
        scrollImn.setBounds(5, 403, 1135, 140);
        panel.add(scrollImn);

        // ── Isi combobox balita ───────────────────────────────────
        Runnable refreshCbo = () -> {
            listBalita = DataStore.getAllBalita();
            cboBalita.removeAllItems();
            for (Balita b : listBalita)
                cboBalita.addItem(b.getNikAnak() + " - " + b.getNama());
        };
        refreshCbo.run();

        // ── Event: pilih balita → isi form + filter kedua tabel ──
        cboBalita.addActionListener(e -> {
            int idx = cboBalita.getSelectedIndex();
            if (idx < 0 || listBalita == null || idx >= listBalita.size()) return;
            Balita b = listBalita.get(idx);

            // Isi form status gizi dari data balita terpilih
            String gizi = b.getStatusGizi();
            cboStatusGizi.setSelectedItem((gizi == null || gizi.equals("-")) ? "Gizi Baik" : gizi);
            String cat = b.getCatatanDiagnosa();
            taCatatan.setText((cat == null || cat.equals("-")) ? "" : cat);

            // Filter tabel pengukuran → hanya milik balita terpilih
            modelPkr.setRowCount(0);
            for (Pengukuran p : DataStore.getAllPengukuran()) {
                if (p.getNikAnak().equals(b.getNikAnak())) {
                    modelPkr.addRow(new Object[]{
                        storeToDisplay(p.getTglPengukuran()),
                        p.getNikAnak(), p.getNamaAnak(), p.getUmur(),
                        p.getBeratBadan() + " kg", p.getTinggiBadan() + " cm",
                        p.getLingkarKepala() + " cm", p.getNamaKader()
                    });
                }
            }

            // Filter tabel imunisasi → hanya milik balita terpilih
            modelImn.setRowCount(0);
            for (Imunisasi im : DataStore.getAllImunisasi()) {
                if (im.getNikAnak().equals(b.getNikAnak())) {
                    modelImn.addRow(new Object[]{
                        storeToDisplay(im.getTglImunisasi()),
                        im.getNikAnak(), im.getNamaAnak(), im.getUmur(),
                        im.getJenisImunisasi(), im.getJenisVitamin(),
                        im.getJenisObat(), im.getNamaKader()
                    });
                }
            }
        });

        // ── Event: simpan status gizi ─────────────────────────────
        btnSimpan.addActionListener(e -> {
            int idx = cboBalita.getSelectedIndex();
            if (idx < 0 || listBalita == null) {
                JOptionPane.showMessageDialog(panel, "Pilih bayi/balita!"); return;
            }
            Balita b    = listBalita.get(idx);
            String gizi = (String) cboStatusGizi.getSelectedItem();
            String cat  = taCatatan.getText().trim();
            boolean ok  = DataStore.updateGiziDiagnosa(b.getNikAnak(), gizi, cat.isEmpty() ? "-" : cat);
            JOptionPane.showMessageDialog(panel,
                ok ? "Status Gizi & Diagnosa berhasil disimpan!" : "Gagal menyimpan.");
            if (ok) refreshCbo.run();
        });
    }

    // DIHAPUS: buildTabRiwayatPengukuran() — sudah dipindah ke dalam buildTabGizi
    // DIHAPUS: buildTabRiwayatImunisasi()  — sudah dipindah ke dalam buildTabGizi

    // ═════════════════════════════════════════════════════════════
    //  loadData — dipanggil DashboardFrame setiap panel dibuka
    // ═════════════════════════════════════════════════════════════
    public void loadData() {
        if (isAdmin) {
            // Isi tabel bidan (read-only)
            tblModelAdmin.setRowCount(0);
            for (Bidan b : DataStore.getAllBidan()) {
                tblModelAdmin.addRow(new Object[]{
                    b.getNikBidan(), b.getNama(),
                    storeToDisplay(b.getTglLahir()),
                    b.getJenisKelamin(), b.getNoBidan(), b.getAlamat(), b.getTelepon()
                });
            }
        } else {
            // REVISI: tidak ada lagi getComponentAt(1)/(2) karena tab riwayat dihapus
            // Cukup refresh combobox balita; tabel filter via event cboBalita
            if (cboBalita == null) return;
            int prevIdx = cboBalita.getSelectedIndex();
            listBalita = DataStore.getAllBalita();
            cboBalita.removeAllItems();
            for (Balita b : listBalita)
                cboBalita.addItem(b.getNikAnak() + " - " + b.getNama());
            // Pertahankan pilihan sebelumnya agar tabel tidak kosong saat refresh
            if (prevIdx >= 0 && prevIdx < cboBalita.getItemCount())
                cboBalita.setSelectedIndex(prevIdx);
            else if (cboBalita.getItemCount() > 0)
                cboBalita.setSelectedIndex(0);
        }
    }

    // ── Helper UI ─────────────────────────────────────────────────
    private void addL(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t); l.setBounds(x, y, 175, 25); l.setFont(UIHelper.fontLabel); p.add(l);
    }
    private JTextField addF(JPanel p, int x, int y, int w) {
        JTextField tf = new JTextField(); tf.setBounds(x, y, w, 25); tf.setFont(UIHelper.fontLabel); p.add(tf); return tf;
    }
}