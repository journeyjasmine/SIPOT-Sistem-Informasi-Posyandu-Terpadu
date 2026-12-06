package views;

import controlers.DataStore;
import models.JadwalPosyandu;
import models.User;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PanelJadwal extends JPanel {

    private boolean isAdmin;
    private User currentUser;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField tTanggal, tTempat;
    private JTextArea tKeterangan;

    private static final DateTimeFormatter FMT_DISPLAY = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FMT_STORE   = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private String displayToStore(String s) {
        if (s == null || s.trim().isEmpty()) return "";
        try { return LocalDate.parse(s.trim(), FMT_DISPLAY).format(FMT_STORE); }
        catch (Exception e) { return null; }
    }
    private String storeToDisplay(String s) {
        if (s == null || s.trim().isEmpty()) return "";
        try { return LocalDate.parse(s.trim(), FMT_STORE).format(FMT_DISPLAY); }
        catch (Exception e) { return s; }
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
                        String raw    = tf.getText();
                        String digits = raw.replaceAll("[^\\d]", "");
                        if (digits.length() > 8) digits = digits.substring(0, 8);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < digits.length(); i++) {
                            if (i == 2 || i == 4) sb.append('-');
                            sb.append(digits.charAt(i));
                        }
                        String result = sb.toString();
                        if (!result.equals(raw)) {
                            tf.setText(result);
                            tf.setCaretPosition(result.length());
                        }
                    } finally { busy = false; }
                });
            }
        });
    }

    public PanelJadwal(User user, boolean isAdmin) {
        this.isAdmin     = isAdmin;
        this.currentUser = user;
        setLayout(null);
        setBackground(UIHelper.colorBg);
        UIHelper.setupFormHeader(this, "JADWAL PELAKSANAAN POSYANDU", "/images/iconbaby.png");
        if (isAdmin) buildFormAdmin();
        buildTable();
        loadData();
    }

    private void buildFormAdmin() {
        JPanel form = new JPanel(null);
        form.setBounds(10, 60, 1155, 175);
        form.setBackground(UIHelper.colorPeach);
        form.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight),
            "Input Jadwal Posyandu"));

        // REVISI: semua label x=20, semua field x=185 — seragam tidak menumpuk
        int lx = 20, fx = 185, fw = 350;

        JLabel lTgl = new JLabel("Tanggal (dd-MM-yyyy):");
        lTgl.setBounds(lx, 25, 160, 25);
        lTgl.setFont(UIHelper.fontLabel);
        form.add(lTgl);
        tTanggal = new JTextField();
        tTanggal.setBounds(fx, 25, 160, 25);  // field tanggal lebih sempit
        tTanggal.setFont(UIHelper.fontLabel);
        form.add(tTanggal);
        pasangAutoFormat(tTanggal);

        JLabel lTpt = new JLabel("Tempat:");
        lTpt.setBounds(lx, 58, 160, 25);
        lTpt.setFont(UIHelper.fontLabel);
        form.add(lTpt);
        tTempat = new JTextField();
        tTempat.setBounds(fx, 58, fw, 25);
        tTempat.setFont(UIHelper.fontLabel);
        form.add(tTempat);

        JLabel lKet = new JLabel("Keterangan:");
        lKet.setBounds(lx, 91, 160, 25);
        lKet.setFont(UIHelper.fontLabel);
        form.add(lKet);
        tKeterangan = new JTextArea();
        tKeterangan.setFont(UIHelper.fontLabel);
        tKeterangan.setLineWrap(true);
        tKeterangan.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(tKeterangan);
        sp.setBounds(fx, 91, fw, 65);
        form.add(sp);

        JButton btnSimpan = UIHelper.createActionButton("SIMPAN JADWAL");
        JButton btnHapus  = UIHelper.createActionButton("HAPUS JADWAL");
        btnSimpan.setBounds(900, 38, 200, 38); form.add(btnSimpan);
        btnHapus.setBounds( 900, 90, 200, 38); form.add(btnHapus);

        add(form);
        btnSimpan.addActionListener(e -> simpanJadwal());
        btnHapus.addActionListener(e  -> hapusJadwal());
    }

    private void buildTable() {
        String[] cols = {"ID", "Tanggal", "Tempat", "Keterangan", "Dibuat Oleh"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(UIHelper.fontLabel);
        table.getTableHeader().setFont(UIHelper.fontBold);
        table.setRowHeight(24);
        table.setSelectionBackground(UIHelper.colorPurpleLight);
        table.getColumnModel().getColumn(3).setPreferredWidth(430);

        JScrollPane scroll = new JScrollPane(table);
        int y = isAdmin ? 248 : 65;
        scroll.setBounds(10, y, 1155, 360);
        add(scroll);

        // Klik baris tabel → isi form
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0 && isAdmin) {
                    // Tanggal di tabel sudah dd-MM-yyyy, langsung set
                    tTanggal.setText((String) tableModel.getValueAt(row, 1));
                    tTempat.setText((String) tableModel.getValueAt(row, 2));
                    tKeterangan.setText((String) tableModel.getValueAt(row, 3));
                }
            }
        });
    }

    public void loadData() {
        tableModel.setRowCount(0);
        for (JadwalPosyandu j : DataStore.getAllJadwal()) {
            tableModel.addRow(new Object[]{
                j.getIdJadwal(),
                storeToDisplay(j.getTanggal()),
                j.getTempat(), j.getKeterangan(), j.getDibuat()
            });
        }
    }

    private void simpanJadwal() {
        String tglDisplay = tTanggal.getText().trim();
        if (tglDisplay.isEmpty() || tTempat.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal dan Tempat wajib diisi!"); return;
        }
        String tglStore = displayToStore(tglDisplay);
        if (tglStore == null) {
            JOptionPane.showMessageDialog(this,
                "⚠ Format Tanggal tidak sesuai!\nFormat: dd-MM-yyyy\nContoh: 15-03-2025",
                "Format Salah", JOptionPane.WARNING_MESSAGE); return;
        }
        JadwalPosyandu j = new JadwalPosyandu(
            DataStore.generateId("JDW"), tglStore,
            tTempat.getText().trim(), tKeterangan.getText().trim(),
            currentUser.getNama());
        DataStore.addJadwal(j);
        JOptionPane.showMessageDialog(this,
            "Jadwal posyandu berhasil disimpan!\nJadwal ini akan tampil di halaman Orang Tua.");
        tTanggal.setText(""); tTempat.setText(""); tKeterangan.setText("");
        loadData();
    }

    private void hapusJadwal() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih jadwal yang akan dihapus!"); return;
        }
        int conf = JOptionPane.showConfirmDialog(this,
            "Hapus jadwal ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            DataStore.deleteJadwal((String) tableModel.getValueAt(row, 0));
            tTanggal.setText(""); tTempat.setText(""); tKeterangan.setText("");
            loadData();
        }
    }
}