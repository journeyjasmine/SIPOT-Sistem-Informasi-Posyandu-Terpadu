package views;

import controlers.DataStore;
import models.Balita;
import models.Kader;
import models.Pengukuran;
import models.User;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelBalita extends JPanel {

    private boolean isAdmin;
    private User currentUser;
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField tNik, tNama, tTglLahir, tUmur, tBerat, tTelepon, tNoKk;
    private JTextField tNikAyah, tNamaAyah, tNikIbu, tNamaIbu;
    private JTextArea  tAlamat;
    private JComboBox<String> cboJK;

    private JTextField tTglUkur, tBB, tTB, tLK;
    private JComboBox<String> cboBalitaUkur;
    private DefaultTableModel modelPkr;

    private static final DateTimeFormatter FMT_DISPLAY = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FMT_STORE   = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public PanelBalita(boolean isAdmin) { this(isAdmin, null); }

    public PanelBalita(boolean isAdmin, User user) {
        this.isAdmin     = isAdmin;
        this.currentUser = user;
        setLayout(null);
        setBackground(UIHelper.colorBg);
        UIHelper.setupFormHeader(this, "DATA BAYI & BALITA + PENGUKURAN", "/images/iconbaby.png");

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(UIHelper.fontBold);
        tabs.setBounds(10, 60, 1155, 545);
        add(tabs);

        JPanel tabBalita = new JPanel(null);
        tabBalita.setBackground(UIHelper.colorBg);
        buildTabBalita(tabBalita);
        tabs.addTab("Data Bayi/Balita", tabBalita);

        JPanel tabUkur = new JPanel(null);
        tabUkur.setBackground(UIHelper.colorBg);
        buildTabPengukuran(tabUkur);
        tabs.addTab("Pengukuran", tabUkur);

        loadData();
    }

    private void pasangAutoFormatTanggal(JTextField tf) {
        tf.setToolTipText("Format: dd-MM-yyyy  contoh: 15-03-2024");
        tf.getDocument().addDocumentListener(new DocumentListener() {
            private boolean sedangFormat = false;
            @Override public void insertUpdate(DocumentEvent e)  { format(); }
            @Override public void removeUpdate(DocumentEvent e)  {}
            @Override public void changedUpdate(DocumentEvent e) {}
            private void format() {
                if (sedangFormat) return;
                SwingUtilities.invokeLater(() -> {
                    if (sedangFormat) return;
                    sedangFormat = true;
                    try {
                        String raw    = tf.getText();
                        String digits = raw.replaceAll("[^\\d]", "");
                        if (digits.length() > 8) digits = digits.substring(0, 8);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < digits.length(); i++) {
                            if (i == 2 || i == 4) sb.append('-');
                            sb.append(digits.charAt(i));
                        }
                        String formatted = sb.toString();
                        if (!formatted.equals(raw)) {
                            tf.setText(formatted);
                            tf.setCaretPosition(formatted.length());
                        }
                    } finally { sedangFormat = false; }
                });
            }
        });
    }

    private String displayToStore(String displayTgl) {
        if (displayTgl == null || displayTgl.trim().isEmpty()) return "";
        try {
            return LocalDate.parse(displayTgl.trim(), FMT_DISPLAY).format(FMT_STORE);
        } catch (Exception e) { return null; }
    }

    private String storeToDisplay(String storeTgl) {
        if (storeTgl == null || storeTgl.trim().isEmpty()) return "";
        try {
            return LocalDate.parse(storeTgl.trim(), FMT_STORE).format(FMT_DISPLAY);
        } catch (Exception e) { return storeTgl; }
    }

    // ─────────────────────────────────────────────────────────────
    //  TAB 1: DATA BAYI/BALITA
    // ─────────────────────────────────────────────────────────────
    private void buildTabBalita(JPanel panel) {
        JPanel form = new JPanel(null);
        form.setBounds(5, 5, 1140, 265);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight),
            "Form Input Bayi/Balita"));

        int lx1 = 15, fx1 = 165, fw = 170,
            lx2 = 370, fx2 = 510,
            lx3 = 710, fx3 = 840;

        addL(form, "NIK Anak (16 digit):",    lx1, 22);  tNik      = addF(form, fx1, 22,  fw);
        addL(form, "Nama Anak:",               lx1, 52);  tNama     = addF(form, fx1, 52,  fw);
        addL(form, "Tgl Lahir (dd-MM-yyyy):",  lx1, 82);
        tTglLahir = addF(form, fx1, 82, fw);
        pasangAutoFormatTanggal(tTglLahir);
        addL(form, "Umur:",                    lx1, 112); tUmur     = addF(form, fx1, 112, fw);
        addL(form, "Berat Lahir (kg):",        lx1, 142); tBerat    = addF(form, fx1, 142, fw);
        addL(form, "No. KK (16 digit):",       lx1, 172); tNoKk     = addF(form, fx1, 172, fw);

        addL(form, "Jenis Kelamin:", lx2, 22);
        cboJK = new JComboBox<>(new String[]{"Laki-laki", "Perempuan"});
        cboJK.setBounds(fx2, 22, fw, 25); form.add(cboJK);

        addL(form, "NIK Ayah (16 digit):", lx2, 52);  tNikAyah  = addF(form, fx2, 52,  fw);
        addL(form, "Nama Ayah:",            lx2, 82);  tNamaAyah = addF(form, fx2, 82,  fw);
        addL(form, "NIK Ibu (16 digit):",  lx2, 112); tNikIbu   = addF(form, fx2, 112, fw);
        addL(form, "Nama Ibu:",             lx2, 142); tNamaIbu  = addF(form, fx2, 142, fw);

        addL(form, "Telepon:", lx3, 22); tTelepon = addF(form, fx3, 22, 160);
        addL(form, "Alamat Lengkap:", lx3, 52);
        tAlamat = new JTextArea();
        form.add(UIHelper.createAlamatArea(tAlamat, fx3, 52, 160, 100));

        JButton btnSimpan = UIHelper.createActionButton("SIMPAN");
        JButton btnHapus  = UIHelper.createActionButton("HAPUS");
        JButton btnAkun   = UIHelper.createActionButton("BUAT AKUN");
        btnSimpan.setBounds(1020, 22,  115, 32); form.add(btnSimpan);
        btnHapus.setBounds( 1020, 62,  115, 32); form.add(btnHapus);
        btnAkun.setBounds(  1020, 102, 115, 32); form.add(btnAkun);
        panel.add(form);

        btnSimpan.addActionListener(e -> simpanBalita());
        btnHapus.addActionListener(e  -> hapusBalita());
        btnAkun.addActionListener(e   -> buatAkunOrangTua());

        String[] cols = {"NIK Anak", "Nama", "Tgl Lahir", "JK", "Umur", "BB Lahir",
                "NIK Ayah", "Nama Ayah", "NIK Ibu", "Nama Ibu",
                "No.KK", "Status Gizi", "Diagnosa"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(UIHelper.fontLabel);
        table.getTableHeader().setFont(UIHelper.fontBold);
        table.setRowHeight(22);
        table.setSelectionBackground(UIHelper.colorPurpleLight);
        table.getColumnModel().getColumn(12).setPreferredWidth(220);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(5, 275, 1140, 255);
        panel.add(scroll);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) isiFormDariTabel(row);
            }
        });
    }

    // ─────────────────────────────────────────────────────────────
    //  TAB 2: PENGUKURAN — REVISI layout tanggal tidak menumpuk
    // ─────────────────────────────────────────────────────────────
    private void buildTabPengukuran(JPanel panel) {
        JPanel form = new JPanel(null);
        form.setBounds(5, 5, 1140, 115);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight),
            "Input Pengukuran Baru"));

        // Baris 1: Pilih Balita | Tgl Pengukuran
        addL(form, "Pilih Balita:", 15, 25);
        cboBalitaUkur = new JComboBox<>();
        cboBalitaUkur.setBounds(115, 25, 320, 25); form.add(cboBalitaUkur);

        // REVISI: label tanggal tidak pakai \n, posisi x digeser aman
        addL(form, "Tgl Pengukuran:", 455, 25);
        tTglUkur = addF(form, 575, 25, 140);
        tTglUkur.setToolTipText("Format: dd-MM-yyyy  contoh: 15-03-2025");
        pasangAutoFormatTanggal(tTglUkur);

        // Baris 2: BB | TB | LK
        addL(form, "Berat Badan (kg):",     15, 65); tBB = addF(form, 170, 65, 100);
        addL(form, "Tinggi Badan (cm):",   290, 65); tTB = addF(form, 435, 65, 100);
        addL(form, "Lingkar Kepala (cm):", 555, 65); tLK = addF(form, 715, 65, 100);

        JButton btnSimpanUkur = UIHelper.createActionButton("SIMPAN PENGUKURAN");
        JButton btnHapusUkur  = UIHelper.createActionButton("HAPUS TERPILIH");
        btnSimpanUkur.setBounds(870, 22, 230, 35); form.add(btnSimpanUkur);
        btnHapusUkur.setBounds( 870, 65, 230, 35); form.add(btnHapusUkur);
        panel.add(form);

        String[] cols2 = {"ID", "Tgl Pengukuran", "NIK Anak", "Nama Anak",
                "Umur", "BB (kg)", "TB (cm)", "LK (cm)", "Kader"};
        modelPkr = new DefaultTableModel(cols2, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblPkr = new JTable(modelPkr);
        tblPkr.setFont(UIHelper.fontLabel);
        tblPkr.getTableHeader().setFont(UIHelper.fontBold);
        tblPkr.setRowHeight(22);
        tblPkr.setSelectionBackground(UIHelper.colorPurpleLight);

        JScrollPane scroll2 = new JScrollPane(tblPkr);
        scroll2.setBounds(5, 120, 1140, 403);
        panel.add(scroll2);

        btnSimpanUkur.addActionListener(e -> {
            int idx = cboBalitaUkur.getSelectedIndex();
            if (idx < 0) { JOptionPane.showMessageDialog(panel, "Pilih balita!"); return; }

            String tglDisplay = tTglUkur.getText().trim();
            if (tglDisplay.isEmpty() || tBB.getText().isEmpty()) {
                JOptionPane.showMessageDialog(panel,
                    "Tanggal dan Berat Badan wajib diisi!"); return;
            }

            String tglStore = displayToStore(tglDisplay);
            if (tglStore == null) {
                JOptionPane.showMessageDialog(panel,
                    "⚠ Format Tanggal Pengukuran tidak sesuai!\n\n"
                    + "Format yang benar: dd-MM-yyyy\n"
                    + "Contoh: 15-03-2025\n\n"
                    + "Yang Anda masukkan: \"" + tglDisplay + "\"",
                    "Format Tanggal Salah", JOptionPane.WARNING_MESSAGE);
                return;
            }

            List<Balita> lb = DataStore.getAllBalita();
            Balita selected  = lb.get(idx);
            String nikKader = "", namaKader = "Kader";
            List<Kader> lk  = DataStore.getAllKader();
            if (currentUser != null && currentUser.getRole().equals("kader")) {
                for (Kader k : lk) {
                    if (k.getNama().equalsIgnoreCase(currentUser.getNama())) {
                        nikKader = k.getNikKader(); namaKader = k.getNama(); break;
                    }
                }
            }
            if (nikKader.isEmpty() && !lk.isEmpty()) {
                nikKader = lk.get(0).getNikKader();
                namaKader = lk.get(0).getNama();
            }
            Pengukuran p = new Pengukuran(
                DataStore.generateId("PKR"), tglStore,
                selected.getNikAnak(), selected.getNama(), selected.getUmur(),
                tBB.getText(), tTB.getText(), tLK.getText(), nikKader, namaKader);
            DataStore.addPengukuran(p);
            JOptionPane.showMessageDialog(panel, "Data pengukuran berhasil disimpan!");
            tTglUkur.setText(""); tBB.setText(""); tTB.setText(""); tLK.setText("");
            refreshPengukuranTable();
        });

        btnHapusUkur.addActionListener(e -> {
            int row = tblPkr.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(panel,
                    "Pilih baris pengukuran yang akan dihapus!"); return;
            }
            int conf = JOptionPane.showConfirmDialog(panel,
                "Hapus data pengukuran ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) {
                DataStore.deletePengukuran((String) modelPkr.getValueAt(row, 0));
                refreshPengukuranTable();
            }
        });
    }

    // ─────────────────────────────────────────────────────────────
    //  LOAD DATA
    // ─────────────────────────────────────────────────────────────
    public void loadData() {
        if (tableModel != null) {
            tableModel.setRowCount(0);
            for (Balita b : DataStore.getAllBalita()) {
                tableModel.addRow(new Object[]{
                    b.getNikAnak(), b.getNama(),
                    storeToDisplay(b.getTglLahir()),
                    b.getJenisKelamin(), b.getUmur(), b.getBeratLahir(),
                    b.getNikAyah(), b.getNamaAyah(),
                    b.getNikIbu(), b.getNamaIbu(),
                    b.getNoKk(), b.getStatusGizi(), b.getCatatanDiagnosa()
                });
            }
        }
        if (cboBalitaUkur != null) {
            cboBalitaUkur.removeAllItems();
            for (Balita b : DataStore.getAllBalita())
                cboBalitaUkur.addItem(b.getNikAnak() + " - " + b.getNama());
        }
        refreshPengukuranTable();
    }

    private void refreshPengukuranTable() {
        if (modelPkr == null) return;
        modelPkr.setRowCount(0);
        for (Pengukuran p : DataStore.getAllPengukuran()) {
            modelPkr.addRow(new Object[]{
                p.getIdPengukuran(),
                storeToDisplay(p.getTglPengukuran()),
                p.getNikAnak(), p.getNamaAnak(), p.getUmur(),
                p.getBeratBadan()    + " kg",
                p.getTinggiBadan()   + " cm",
                p.getLingkarKepala() + " cm",
                p.getNamaKader()
            });
        }
    }

    // ─────────────────────────────────────────────────────────────
    //  AKSI FORM
    // ─────────────────────────────────────────────────────────────
    private void isiFormDariTabel(int row) {
        tNik.setText((String)      tableModel.getValueAt(row, 0));
        tNama.setText((String)     tableModel.getValueAt(row, 1));
        tTglLahir.setText((String) tableModel.getValueAt(row, 2));
        cboJK.setSelectedItem(     tableModel.getValueAt(row, 3));
        tUmur.setText((String)     tableModel.getValueAt(row, 4));
        tBerat.setText((String)    tableModel.getValueAt(row, 5));
        tNikAyah.setText((String)  tableModel.getValueAt(row, 6));
        tNamaAyah.setText((String) tableModel.getValueAt(row, 7));
        tNikIbu.setText((String)   tableModel.getValueAt(row, 8));
        tNamaIbu.setText((String)  tableModel.getValueAt(row, 9));
        tNoKk.setText((String)     tableModel.getValueAt(row, 10));
    }

    private void simpanBalita() {
        String nik        = tNik.getText().trim();
        String nikAyah    = tNikAyah.getText().trim();
        String nikIbu     = tNikIbu.getText().trim();
        String noKk       = tNoKk.getText().trim();
        String tglDisplay = tTglLahir.getText().trim();

        if (nik.isEmpty() || tNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIK Anak dan Nama wajib diisi!"); return;
        }
        if (!UIHelper.validasiNIK(nik))
            { UIHelper.showNIKWarning(this, "NIK Anak", nik);   return; }
        if (!nikAyah.isEmpty() && !UIHelper.validasiNIK(nikAyah))
            { UIHelper.showNIKWarning(this, "NIK Ayah", nikAyah); return; }
        if (!nikIbu.isEmpty()  && !UIHelper.validasiNIK(nikIbu))
            { UIHelper.showNIKWarning(this, "NIK Ibu",  nikIbu);  return; }
        if (!noKk.isEmpty()    && !UIHelper.validasiNIK(noKk))
            { UIHelper.showNIKWarning(this, "No. KK",   noKk);    return; }

        String tglStore = "";
        if (!tglDisplay.isEmpty()) {
            tglStore = displayToStore(tglDisplay);
            if (tglStore == null) {
                JOptionPane.showMessageDialog(this,
                    "⚠ Format Tanggal Lahir tidak sesuai!\n\n"
                    + "Format yang benar: dd-MM-yyyy\n"
                    + "Contoh: 15-03-2024\n\n"
                    + "Yang Anda masukkan: \"" + tglDisplay + "\"",
                    "Format Tanggal Salah", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        Balita b = new Balita(0, nik, tNama.getText().trim(), tglStore,
            (String) cboJK.getSelectedItem(),
            tUmur.getText().trim(), tBerat.getText().trim(),
            nikAyah, tNamaAyah.getText().trim(),
            nikIbu,  tNamaIbu.getText().trim(),
            noKk, tAlamat.getText().trim(), tTelepon.getText().trim());

        boolean ok = (DataStore.findBalitaByNik(nik) != null)
                     ? DataStore.updateBalita(b)
                     : DataStore.addBalita(b);

        JOptionPane.showMessageDialog(this,
            ok ? "Data berhasil disimpan!" : "Gagal menyimpan data.");
        if (ok) { loadData(); bersihForm(); }
    }

    private void hapusBalita() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return;
        }
        int conf = JOptionPane.showConfirmDialog(this,
            "Hapus data balita ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            DataStore.deleteBalita((String) tableModel.getValueAt(row, 0));
            loadData(); bersihForm();
        }
    }

    private void buatAkunOrangTua() {
        String nikAnak = tNik.getText().trim();
        String namaIbu = tNamaIbu.getText().trim();
        if (nikAnak.isEmpty() || namaIbu.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Isi NIK Anak dan Nama Ibu terlebih dahulu!"); return;
        }
        JPanel p = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField     txtUsr = new JTextField();
        JPasswordField txtPwd = new JPasswordField();
        p.add(new JLabel("Username:")); p.add(txtUsr);
        p.add(new JLabel("Password:")); p.add(txtPwd);
        int res = JOptionPane.showConfirmDialog(this, p,
            "Buat Akun Orang Tua: " + namaIbu, JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            String usr = txtUsr.getText().trim();
            String pwd = new String(txtPwd.getPassword()).trim();
            if (usr.isEmpty() || pwd.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Username dan password tidak boleh kosong!"); return;
            }
            models.User u = new models.User(
                DataStore.getAllUser().size() + 1,
                namaIbu, usr, pwd, "orangtua", nikAnak);
            boolean ok = DataStore.addUser(u);
            JOptionPane.showMessageDialog(this,
                ok ? "Akun orang tua berhasil dibuat!\nUsername: " + usr + "\nPassword: " + pwd
                   : "Username sudah digunakan.");
        }
    }

    private void bersihForm() {
        tNik.setText(""); tNama.setText(""); tTglLahir.setText("");
        tUmur.setText(""); tBerat.setText(""); tNoKk.setText("");
        tNikAyah.setText(""); tNamaAyah.setText("");
        tNikIbu.setText(""); tNamaIbu.setText("");
        tAlamat.setText(""); tTelepon.setText("");
        cboJK.setSelectedIndex(0);
        if (table != null) table.clearSelection();
    }

    // ─────────────────────────────────────────────────────────────
    //  HELPER UI
    // ─────────────────────────────────────────────────────────────
    private void addL(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t);
        l.setBounds(x, y, 165, 25);
        l.setFont(UIHelper.fontLabel);
        p.add(l);
    }

    private JTextField addF(JPanel p, int x, int y, int w) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, w, 25);
        tf.setFont(UIHelper.fontLabel);
        p.add(tf);
        return tf;
    }
}