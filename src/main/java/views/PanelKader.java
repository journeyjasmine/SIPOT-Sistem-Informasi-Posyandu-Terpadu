package views;

import controlers.DataStore;
import models.Kader;
import models.User;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PanelKader extends JPanel {

    private boolean isAdmin;
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField tNik, tNama, tTglLahir, tTelepon;
    private JTextArea  tAlamat;
    private JComboBox<String> cboJK, cboJabatan;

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

    public PanelKader(boolean isAdmin) {
        this.isAdmin = isAdmin;
        setLayout(null);
        setBackground(UIHelper.colorBg);
        UIHelper.setupFormHeader(this, "DATA KADER", "/images/personicon.png");
        if (isAdmin) buildForm();
        buildTable();
        loadData();
    }

    private void buildForm() {
        JPanel form = new JPanel(null);
        form.setBounds(10, 60, 1155, 230);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight), "Form Input Kader"));

        int lx1 = 15, fx1 = 165, fw1 = 185, lx2 = 390, fx2 = 530, fw2 = 185;

        addL(form, "NIK Kader (16 digit):",   lx1, 25); tNik      = addF(form, fx1, 25, fw1);
        addL(form, "Nama Kader:",              lx1, 58); tNama     = addF(form, fx1, 58, fw1);
        addL(form, "Tgl Lahir:", lx1, 91); tTglLahir = addF(form, fx1, 91, fw1);
        pasangAutoFormat(tTglLahir);
        addL(form, "Telepon:",                lx1,124); tTelepon  = addF(form, fx1,124, fw1);

        addL(form, "Jenis Kelamin:", lx2, 25);
        cboJK = new JComboBox<>(new String[]{"Perempuan", "Laki-laki"});
        cboJK.setBounds(fx2, 25, fw2, 25); form.add(cboJK);

        addL(form, "Jabatan:", lx2, 58);
        cboJabatan = new JComboBox<>(new String[]{"Ketua", "Sekretaris", "Bendahara", "Anggota"});
        cboJabatan.setBounds(fx2, 58, fw2, 25); form.add(cboJabatan);

        addL(form, "Alamat Lengkap:", lx2, 91);
        tAlamat = new JTextArea();
        form.add(UIHelper.createAlamatArea(tAlamat, fx2, 91, 400, 65));

        JButton btnSimpan   = UIHelper.createActionButton("SIMPAN");
        JButton btnHapus    = UIHelper.createActionButton("HAPUS");
        JButton btnBuatAkun = UIHelper.createActionButton("BUAT AKUN");
        btnSimpan.setBounds(955, 25, 130, 32);    form.add(btnSimpan);
        btnHapus.setBounds(955, 67, 130, 32);     form.add(btnHapus);
        btnBuatAkun.setBounds(955, 109, 130, 32); form.add(btnBuatAkun);
        add(form);

        btnSimpan.addActionListener(e   -> simpanKader());
        btnHapus.addActionListener(e    -> hapusKader());
        btnBuatAkun.addActionListener(e -> buatAkunKader());
    }

    private void buildTable() {
        String[] cols = {"NIK Kader", "Nama", "Tgl Lahir", "Jenis Kelamin", "Jabatan", "Alamat", "Telepon"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(UIHelper.fontLabel);
        table.getTableHeader().setFont(UIHelper.fontBold);
        table.setRowHeight(22);
        table.setSelectionBackground(UIHelper.colorPurpleLight);
        table.getColumnModel().getColumn(5).setPreferredWidth(320);

        JScrollPane scroll = new JScrollPane(table);
        int yPos = isAdmin ? 298 : 65;
        scroll.setBounds(10, yPos, 1155, 305);
        add(scroll);

        if (isAdmin) {
            table.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                    int row = table.getSelectedRow();
                    if (row >= 0) isiFormDariTabel(row);
                }
            });
        }
    }

    public void loadData() {
        tableModel.setRowCount(0);
        for (Kader k : DataStore.getAllKader()) {
            tableModel.addRow(new Object[]{
                k.getNikKader(), k.getNama(),
                storeToDisplay(k.getTglLahir()), // konversi ke dd-MM-yyyy
                k.getJenisKelamin(), k.getJabatan(), k.getAlamat(), k.getTelepon()
            });
        }
    }

    private void isiFormDariTabel(int row) {
        tNik.setText((String) tableModel.getValueAt(row, 0));
        tNama.setText((String) tableModel.getValueAt(row, 1));
        tTglLahir.setText((String) tableModel.getValueAt(row, 2)); // sudah dd-MM-yyyy
        cboJK.setSelectedItem(tableModel.getValueAt(row, 3));
        cboJabatan.setSelectedItem(tableModel.getValueAt(row, 4));
        tAlamat.setText((String) tableModel.getValueAt(row, 5));
        tTelepon.setText((String) tableModel.getValueAt(row, 6));
    }

    private void simpanKader() {
        String nik        = tNik.getText().trim();
        String tglDisplay = tTglLahir.getText().trim();

        if (nik.isEmpty() || tNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIK dan Nama wajib diisi!"); return;
        }
        if (!UIHelper.validasiNIK(nik)) { UIHelper.showNIKWarning(this, "NIK Kader", nik); return; }

        String tglStore = "";
        if (!tglDisplay.isEmpty()) {
            tglStore = displayToStore(tglDisplay);
            if (tglStore == null) {
                JOptionPane.showMessageDialog(this,
                    "⚠ Format Tanggal Lahir tidak sesuai!\nFormat: dd-MM-yyyy\nContoh: 15-03-1990",
                    "Format Salah", JOptionPane.WARNING_MESSAGE); return;
            }
        }

        Kader k = new Kader(0, nik, tNama.getText().trim(), tglStore,
            (String) cboJK.getSelectedItem(), (String) cboJabatan.getSelectedItem(),
            tAlamat.getText().trim(), tTelepon.getText().trim());

        boolean ok;
        if (DataStore.findKaderByNik(nik) != null) ok = DataStore.updateKader(k);
        else ok = DataStore.addKader(k);

        JOptionPane.showMessageDialog(this, ok ? "Data kader berhasil disimpan!" : "Gagal menyimpan data.");
        if (ok) { loadData(); bersihForm(); }
    }

    private void hapusKader() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data kader dari tabel!"); return; }
        int conf = JOptionPane.showConfirmDialog(this, "Hapus data kader ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            DataStore.deleteKader((String) tableModel.getValueAt(row, 0));
            loadData(); bersihForm();
        }
    }

    private void buatAkunKader() {
        String nama = tNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Isi data kader terlebih dahulu atau pilih dari tabel!"); return;
        }
        JPanel p = new JPanel(new GridLayout(3, 2, 5, 5));
        p.add(new JLabel("Nama Kader:")); p.add(new JLabel(nama));
        JTextField     txtUsr = new JTextField();
        JPasswordField txtPwd = new JPasswordField();
        p.add(new JLabel("Username:")); p.add(txtUsr);
        p.add(new JLabel("Password:")); p.add(txtPwd);
        int res = JOptionPane.showConfirmDialog(this, p, "Buat Akun Kader: " + nama, JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            String usr = txtUsr.getText().trim();
            String pwd = new String(txtPwd.getPassword()).trim();
            if (usr.isEmpty() || pwd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username dan password tidak boleh kosong!"); return;
            }
            User u = new User(DataStore.getAllUser().size() + 1, nama, usr, pwd, "kader");
            boolean ok = DataStore.addUser(u);
            JOptionPane.showMessageDialog(this,
                ok ? "Akun kader berhasil dibuat!\nUsername: " + usr + "\nPassword: " + pwd
                   : "Username sudah digunakan, coba yang lain.");
        }
    }

    private void bersihForm() {
        tNik.setText(""); tNama.setText(""); tTglLahir.setText(""); tTelepon.setText("");
        tAlamat.setText(""); cboJK.setSelectedIndex(0); cboJabatan.setSelectedIndex(0);
        table.clearSelection();
    }

    private void addL(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t); l.setBounds(x, y, 165, 25); l.setFont(UIHelper.fontLabel); p.add(l);
    }
    private JTextField addF(JPanel p, int x, int y, int w) {
        JTextField tf = new JTextField(); tf.setBounds(x, y, w, 25); tf.setFont(UIHelper.fontLabel); p.add(tf); return tf;
    }
}