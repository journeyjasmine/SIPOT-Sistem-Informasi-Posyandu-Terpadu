package views;

import controlers.DataStore;
import models.Balita;
import models.Imunisasi;
import models.Kader;
import models.User;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelImunisasi extends JPanel {

    private User currentUser;
    private DefaultTableModel tableModel;
    private JTable table;
    private JComboBox<String> cboBalita, cboImunisasi, cboVitamin, cboObat;
    private JTextField tTgl;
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

    private void pasangAutoFormat(JTextField tf) {
        tf.setToolTipText("Format: dd-MM-yyyy  contoh: 15-03-2025");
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

    public PanelImunisasi(User user) {
        this.currentUser = user;
        setLayout(null);
        setBackground(UIHelper.colorBg);
        UIHelper.setupFormHeader(this, "DATA IMUNISASI", "/images/iconinjection.png");
        buildForm();
        buildTable();
        loadData();
    }

    private void buildForm() {
        JPanel form = new JPanel(null);
        form.setBounds(10, 60, 1155, 185);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight), "Form Input Imunisasi"));

        addLbl(form, "Pilih Balita:", 15, 25);
        cboBalita = new JComboBox<>();
        cboBalita.setBounds(140, 25, 320, 25); form.add(cboBalita);

        addLbl(form, "Tgl Imunisasi:", 480, 25);
        tTgl = new JTextField(); tTgl.setBounds(610, 25, 150, 25);
        tTgl.setFont(UIHelper.fontLabel); form.add(tTgl);
        pasangAutoFormat(tTgl);

        addLbl(form, "Jenis Imunisasi:", 15, 65);
        cboImunisasi = new JComboBox<>(new String[]{
            "-", "BCG", "DPT-HB-Hib", "Polio", "Campak-Rubella (MR)",
            "Hepatitis B", "IPV", "JE", "PCV", "Rotavirus"});
        cboImunisasi.setBounds(140, 65, 200, 25); form.add(cboImunisasi);

        addLbl(form, "Vitamin:", 360, 65);
        cboVitamin = new JComboBox<>(new String[]{
            "-", "Vitamin A (Dosis Biru)", "Vitamin A (Dosis Merah)", "Vitamin D"});
        cboVitamin.setBounds(440, 65, 240, 25); form.add(cboVitamin);

        addLbl(form, "Obat:", 700, 65);
        cboObat = new JComboBox<>(new String[]{
            "-", "Oralit", "Zinc", "Amoxicillin", "Paracetamol", "Albendazol"});
        cboObat.setBounds(755, 65, 200, 25); form.add(cboObat);

        JButton btnSimpan = UIHelper.createActionButton("SIMPAN");
        JButton btnHapus  = UIHelper.createActionButton("HAPUS");
        btnSimpan.setBounds(985, 35, 130, 35); form.add(btnSimpan);
        btnHapus.setBounds(985, 85, 130, 35);  form.add(btnHapus);

        add(form);
        btnSimpan.addActionListener(e -> simpan());
        btnHapus.addActionListener(e  -> hapus());
    }

    private void buildTable() {
        String[] cols = {"ID", "Tgl Imunisasi", "NIK Anak", "Nama Anak", "Umur",
                "Imunisasi", "Vitamin", "Obat", "Kader"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(UIHelper.fontLabel);
        table.getTableHeader().setFont(UIHelper.fontBold);
        table.setRowHeight(22);
        table.setSelectionBackground(UIHelper.colorPurpleLight);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(10, 255, 1155, 345);
        add(scroll);
    }

    public void loadData() {
        listBalita = DataStore.getAllBalita();
        cboBalita.removeAllItems();
        for (Balita b : listBalita)
            cboBalita.addItem(b.getNikAnak() + " - " + b.getNama());

        tableModel.setRowCount(0);
        for (Imunisasi im : DataStore.getAllImunisasi()) {
            tableModel.addRow(new Object[]{
                im.getIdImunisasi(),
                storeToDisplay(im.getTglImunisasi()), // konversi ke dd-MM-yyyy
                im.getNikAnak(), im.getNamaAnak(), im.getUmur(),
                im.getJenisImunisasi(), im.getJenisVitamin(), im.getJenisObat(), im.getNamaKader()
            });
        }
    }

    private void simpan() {
        int idx = cboBalita.getSelectedIndex();
        String tglDisplay = tTgl.getText().trim();
        if (idx < 0 || tglDisplay.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih balita dan isi tanggal!"); return;
        }
        String tglStore = displayToStore(tglDisplay);
        if (tglStore == null) {
            JOptionPane.showMessageDialog(this,
                "⚠ Format Tanggal tidak sesuai!\nFormat: dd-MM-yyyy\nContoh: 15-03-2025",
                "Format Salah", JOptionPane.WARNING_MESSAGE); return;
        }
        Balita b = listBalita.get(idx);
        String nikKader = "", namaKader = (currentUser != null) ? currentUser.getNama() : "Kader";
        List<Kader> lk = DataStore.getAllKader();
        if (currentUser != null) {
            for (Kader k : lk) {
                if (k.getNama().equalsIgnoreCase(currentUser.getNama())) {
                    nikKader = k.getNikKader(); namaKader = k.getNama(); break;
                }
            }
        }
        if (nikKader.isEmpty() && !lk.isEmpty()) {
            nikKader = lk.get(0).getNikKader(); namaKader = lk.get(0).getNama();
        }
        Imunisasi im = new Imunisasi(
            DataStore.generateId("IMN"), tglStore,
            b.getNikAnak(), b.getNama(), b.getUmur(),
            (String) cboImunisasi.getSelectedItem(),
            (String) cboVitamin.getSelectedItem(),
            (String) cboObat.getSelectedItem(),
            nikKader, namaKader);
        DataStore.addImunisasi(im);
        JOptionPane.showMessageDialog(this, "Data imunisasi berhasil disimpan!");
        bersihForm();
        loadData();
    }

    private void hapus() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih baris yang akan dihapus!"); return; }
        int conf = JOptionPane.showConfirmDialog(this, "Hapus data imunisasi ini?",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            DataStore.deleteImunisasi((String) tableModel.getValueAt(row, 0));
            loadData();
        }
    }

    private void bersihForm() {
        tTgl.setText("");
        cboImunisasi.setSelectedIndex(0);
        cboVitamin.setSelectedIndex(0);
        cboObat.setSelectedIndex(0);
    }

    private void addLbl(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t); l.setBounds(x, y, 135, 25);
        l.setFont(UIHelper.fontLabel); p.add(l);
    }
}