package views;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * UIHelper: Konstanta warna, font, dan helper validasi UI.
 *
 * REVISI:
 * - validasiNIK(): pesan peringatan kini menyertakan CONTOH dan jumlah digit yang sudah diketik.
 * - validasiTanggal(): method baru, format harus yyyy-MM-dd.
 * - showTanggalWarning(): pesan peringatan format tanggal.
 */
public class UIHelper {

    public static final Color colorBg          = new Color(253, 245, 235);
    public static final Color colorSidebar     = new Color(245, 230, 255);
    public static final Color colorMenuHeader  = new Color(200, 170, 230);
    public static final Color colorPurple      = new Color(150, 100, 200);
    public static final Color colorPurpleLight = new Color(190, 160, 220);
    public static final Color colorPeach       = new Color(255, 240, 220);
    public static final Color colorHeader      = new Color(180, 140, 210);
    public static final Color colorWarning     = new Color(255, 80, 80);

    public static final Font fontTitle  = new Font("Arial", Font.BOLD, 16);
    public static final Font fontLabel  = new Font("Arial", Font.PLAIN, 12);
    public static final Font fontBold   = new Font("Arial", Font.BOLD, 12);
    public static final Font fontButton = new Font("Arial", Font.BOLD, 11);

    // ========================= VALIDASI NIK =========================

    /**
     * NIK valid jika tepat 16 karakter angka.
     */
    public static boolean validasiNIK(String nik) {
        return nik != null && nik.trim().matches("\\d{16}");
    }

    /**
     * REVISI: Peringatan NIK menyertakan:
     * - Label field mana yang salah (misal "NIK Ayah")
     * - Berapa digit yang sudah dimasukkan
     * - Contoh NIK yang benar
     */
    public static void showNIKWarning(Component parent, String namaField, String nilaiSaatIni) {
        int jumlahDigit = nilaiSaatIni == null ? 0 : nilaiSaatIni.replaceAll("\\D", "").length();
        String pesan =
            "⚠ " + namaField + " tidak valid!\n\n"
            + "NIK harus terdiri dari 16 digit angka.\n"
            + "Saat ini baru diisi: " + jumlahDigit + " digit.\n"
            + "Masih kurang: " + (16 - jumlahDigit) + " digit.\n\n"
            + "Contoh NIK yang benar: 3204010101800001";
        JOptionPane.showMessageDialog(parent, pesan,
            "Peringatan - " + namaField + " Tidak Valid", JOptionPane.WARNING_MESSAGE);
    }

    /** Overload tanpa keterangan nilai (fallback) */
    public static void showNIKWarning(Component parent) {
        showNIKWarning(parent, "NIK", "");
    }

    // ========================= VALIDASI TANGGAL =========================

    /**
     * REVISI: Format tanggal wajib yyyy-MM-dd (contoh: 2024-03-15).
     */
    public static boolean validasiTanggal(String tgl) {
        if (tgl == null || tgl.trim().isEmpty()) return false;
        return tgl.trim().matches("\\d{4}-\\d{2}-\\d{2}");
    }

    /**
     * Peringatan format tanggal salah.
     */
    public static void showTanggalWarning(Component parent, String namaField, String nilaiSaatIni) {
        String pesan =
            "⚠ Format " + namaField + " tidak sesuai!\n\n"
            + "Format yang benar: yyyy-MM-dd\n"
            + "Contoh yang benar : 2024-03-15\n\n"
            + "Yang Anda masukkan: \"" + (nilaiSaatIni == null ? "" : nilaiSaatIni) + "\"\n\n"
            + "Pastikan tahun 4 digit, bulan 2 digit, tanggal 2 digit,\n"
            + "dipisahkan tanda minus (-).";
        JOptionPane.showMessageDialog(parent, pesan,
            "Format Tanggal Salah - " + namaField, JOptionPane.WARNING_MESSAGE);
    }

    // ========================= HELPER KOMPONEN =========================

    public static JScrollPane createAlamatArea(JTextArea ta, int x, int y, int w, int h) {
        ta.setFont(fontLabel);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(ta);
        sp.setBounds(x, y, w, h);
        return sp;
    }

    public static JLabel createLogoLabel(String path, int x, int y, int w, int h) {
        JLabel lbl = new JLabel();
        try {
            URL imgURL = UIHelper.class.getResource(path);
            if (imgURL != null) {
                Image img = new ImageIcon(imgURL).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                lbl.setIcon(new ImageIcon(img));
            } else {
                lbl.setText("🏥");
                lbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
            }
        } catch (Exception e) {
            lbl.setText("🏥");
        }
        lbl.setBounds(x, y, w, h);
        return lbl;
    }

    public static void setupFormHeader(JPanel panel, String title, String iconPath) {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        header.setBackground(colorHeader);
        header.setBounds(0, 0, 1200, 55);
        try {
            URL imgURL = UIHelper.class.getResource(iconPath);
            if (imgURL != null) {
                Image img = new ImageIcon(imgURL).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
                header.add(new JLabel(new ImageIcon(img)));
            }
        } catch (Exception ignored) {}
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Arial", Font.BOLD, 18));
        lbl.setForeground(Color.WHITE);
        header.add(lbl);
        panel.add(header);
    }

    public static void addSidebarHeader(JPanel panel, String text, int y) {
        JLabel lbl = new JLabel("  " + text, SwingConstants.LEFT);
        lbl.setBounds(0, y, 175, 25);
        lbl.setFont(new Font("Arial", Font.BOLD, 11));
        lbl.setForeground(new Color(80, 50, 120));
        lbl.setBackground(colorMenuHeader);
        lbl.setOpaque(true);
        panel.add(lbl);
    }

    public static JButton addSidebarButton(JPanel panel, String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(10, y, 155, 30);
        btn.setBackground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.PLAIN, 11));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorPurpleLight, 1),
                BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btn);
        return btn;
    }

    public static JButton createActionButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFont(fontBold);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    static PopupMenu createLogoLabel(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
