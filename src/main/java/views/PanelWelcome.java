package views;

import models.User;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * PanelWelcome: Halaman selamat datang setelah login.
 * Menampilkan informasi user dan panduan menu sesuai role.
 */
public class PanelWelcome extends JPanel {

    public PanelWelcome(User user) {
        setLayout(new BorderLayout());
        setBackground(UIHelper.colorBg);

        JPanel center = new JPanel(null);
        center.setBackground(UIHelper.colorBg);

        // Logo besar
        JLabel lblImg = new JLabel();
        try {
            URL url = getClass().getResource("c:/logo_sipot/welcome.png");
            if (url == null) url = getClass().getResource("c:/logo_sipot/welcome.png");
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
                lblImg.setIcon(new ImageIcon(img));
            } else {
                lblImg.setText("🏥");
                lblImg.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
            }
        } catch (Exception e) {
            lblImg.setText("🏥");
            lblImg.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        }
        lblImg.setBounds(500, 30, 200, 200);
        lblImg.setHorizontalAlignment(SwingConstants.CENTER);
        center.add(lblImg);

        JLabel lblWelcome = new JLabel("Selamat Datang, " + user.getNama() + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));
        lblWelcome.setForeground(new Color(100, 50, 150));
        lblWelcome.setBounds(100, 250, 1000, 35);
        center.add(lblWelcome);

        JLabel lblRole = new JLabel("Role: " + user.getRoleInfo(), SwingConstants.CENTER);
        lblRole.setFont(new Font("Arial", Font.ITALIC, 15));
        lblRole.setForeground(Color.GRAY);
        lblRole.setBounds(100, 295, 1000, 28);
        center.add(lblRole);

        JLabel lblDesc = new JLabel(
            "<html><center>SIPOT - Sistem Informasi Posyandu Terintegrasi | Posyandu Bougenville 2<br><br>"
            + "Pilih menu di sebelah kiri untuk memulai.</center></html>",
            SwingConstants.CENTER);
        lblDesc.setFont(new Font("Arial", Font.PLAIN, 13));
        lblDesc.setForeground(new Color(80, 80, 80));
        lblDesc.setBounds(100, 335, 1000, 55);
        center.add(lblDesc);

        // Info role
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBounds(250, 400, 700, 90);
        infoPanel.setBackground(UIHelper.colorPeach);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIHelper.colorPurpleLight, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        JLabel lblInfo = new JLabel("<html>" + getRoleDescription(user.getRole()) + "</html>", SwingConstants.CENTER);
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 12));
        infoPanel.add(lblInfo, BorderLayout.CENTER);
        center.add(infoPanel);

        add(center, BorderLayout.CENTER);
    }

    /** Deskripsi panduan per role */
    private String getRoleDescription(String role) {
        switch (role) {
            case "admin":
                return "Anda login sebagai <b>Admin Puskesmas</b>.<br>"
                    + "Anda dapat mengelola Data Kader, Bidan, Bayi/Balita, Imunisasi, Kematian, dan Jadwal Posyandu.";
            case "kader":
                return "Anda login sebagai <b>Kader Posyandu</b>.<br>"
                    + "Anda dapat mengelola Data Bayi & Balita (termasuk Pengukuran) dan Imunisasi.";
            case "bidan":
                return "Anda login sebagai <b>Bidan</b>.<br>"
                    + "Anda dapat melihat riwayat pengukuran & imunisasi dari Kader, lalu mengisi Status Gizi dan Catatan Diagnosa.";
            case "orangtua":
                return "Anda login sebagai <b>Orang Tua</b>.<br>"
                    + "Anda dapat melihat data bayi, riwayat pengukuran, imunisasi, jadwal posyandu, dan catatan dari bidan.";
            default:
                return "Selamat datang di SIPOT.";
        }
    }
}
