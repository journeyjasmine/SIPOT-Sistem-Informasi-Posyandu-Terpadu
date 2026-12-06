package views;

import models.User;
import javax.swing.*;
import java.awt.*;

/**
 * DashboardFrame: Frame utama setelah login berhasil.
 * REVISI:
 * - Tombol KELUAR dipindah ke BAWAH SIDEBAR dengan JPanel terpisah agar tidak tertutup footer.
 * - Sidebar menggunakan BorderLayout: NORTH=menu, SOUTH=tombol keluar.
 */
public class DashboardFrame extends JFrame {

    private JPanel contentPanel;
    private CardLayout cardLayout;
    private User currentUser;

    public DashboardFrame(User user) {
        this.currentUser = user;
        setTitle("SIPOT - " + user.getNama() + " [" + user.getRoleInfo() + "]");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        // =================== HEADER ===================
        JPanel headerPanel = new JPanel(null);
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setPreferredSize(new Dimension(0, 100));
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, UIHelper.colorPurpleLight));

                   // --- Bagian LOGO di Header (sama seperti LoginFrame) ---
            JLabel lblLogo = new JLabel();
            try {
                String folderPath = "C:\\logo_sipot\\";
                java.io.File fileJpg  = new java.io.File(folderPath + "logo.jpg");
                java.io.File fileJpeg = new java.io.File(folderPath + "logo.jpeg");
                java.io.File filePng  = new java.io.File(folderPath + "logo.png");

                String pathFix = "";
                if      (fileJpg.exists())  pathFix = fileJpg.getAbsolutePath();
                else if (fileJpeg.exists()) pathFix = fileJpeg.getAbsolutePath();
                else if (filePng.exists())  pathFix = filePng.getAbsolutePath();

                if (!pathFix.isEmpty()) {
                    Image img = new ImageIcon(pathFix).getImage()
                                    .getScaledInstance(85, 88, Image.SCALE_SMOOTH);
                    lblLogo.setIcon(new ImageIcon(img));
                    lblLogo.setText("");
                } else {
                    lblLogo.setText("SIPOT");
                    lblLogo.setFont(new Font("Arial", Font.BOLD, 18));
                    lblLogo.setForeground(Color.GRAY);
                    lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
                }
            } catch (Exception e) {
                lblLogo.setText("SIPOT");
                lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
            }
            lblLogo.setBounds(10, 5, 85, 88);
            headerPanel.add(lblLogo);
        
        JLabel lblSipot = new JLabel("SIPOT", SwingConstants.CENTER);
        lblSipot.setFont(new Font("Arial", Font.BOLD, 22));
        lblSipot.setForeground(Color.BLACK);
        lblSipot.setBounds(200, 12, 700, 25);
        headerPanel.add(lblSipot);

        JLabel lblSub1 = new JLabel("Sistem Informasi Posyandu Terintegrasi", SwingConstants.CENTER);
        lblSub1.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSub1.setForeground(Color.BLACK);
        lblSub1.setBounds(200, 42, 700, 20);
        headerPanel.add(lblSub1);

        JLabel lblSub2 = new JLabel("Posyandu Bougenville 2", SwingConstants.CENTER);
        lblSub2.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSub2.setForeground(Color.BLACK);
        lblSub2.setBounds(200, 64, 700, 20);
        headerPanel.add(lblSub2);

        JLabel lblUserName = new JLabel(user.getNama(), SwingConstants.RIGHT);
        lblUserName.setFont(new Font("Arial", Font.BOLD, 16));
        lblUserName.setForeground(Color.BLACK);
        lblUserName.setBounds(940, 28, 230, 22);
        headerPanel.add(lblUserName);

        JLabel lblUserRole = new JLabel(user.getRoleInfo(), SwingConstants.RIGHT);
        lblUserRole.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUserRole.setForeground(Color.GRAY);
        lblUserRole.setBounds(940, 52, 230, 18);
        headerPanel.add(lblUserRole);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // =================== SIDEBAR ===================
        // REVISI: pakai BorderLayout agar tombol KELUAR selalu di bawah, tidak tertutup footer
        JPanel sidebarWrapper = new JPanel(new BorderLayout());
        sidebarWrapper.setBackground(UIHelper.colorSidebar);
        sidebarWrapper.setPreferredSize(new Dimension(180, 0));
        sidebarWrapper.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, UIHelper.colorPurpleLight));

        // Panel menu (atas)
        JPanel sidebarMenu = new JPanel(null);
        sidebarMenu.setBackground(UIHelper.colorSidebar);

        JLabel lblMenu = new JLabel("MENU UTAMA", SwingConstants.CENTER);
        lblMenu.setOpaque(true);
        lblMenu.setBackground(UIHelper.colorMenuHeader);
        lblMenu.setBounds(0, 0, 180, 32);
        lblMenu.setFont(UIHelper.fontBold);
        sidebarMenu.add(lblMenu);

        // Panel tombol keluar (bawah) — selalu terlihat karena di SOUTH
        JPanel sidebarBottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        sidebarBottom.setBackground(UIHelper.colorSidebar);
        sidebarBottom.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIHelper.colorPurpleLight));

        JButton btnKeluar = new JButton("KELUAR");
        btnKeluar.setPreferredSize(new Dimension(150, 36));
        btnKeluar.setBackground(new Color(210, 70, 70));
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setFont(new Font("Arial", Font.BOLD, 12));
        btnKeluar.setFocusPainted(false);
        btnKeluar.setOpaque(true);
        btnKeluar.setContentAreaFilled(true);
        btnKeluar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKeluar.setBorder(BorderFactory.createLineBorder(new Color(180, 40, 40), 2));
        // Paksa warna teks agar tidak ditimpa LAF
        btnKeluar.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnKeluar.setBackground(new Color(210, 70, 70));
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        sidebarBottom.add(btnKeluar);

        sidebarWrapper.add(sidebarMenu, BorderLayout.CENTER);
        sidebarWrapper.add(sidebarBottom, BorderLayout.SOUTH);

        // =================== CONTENT PANEL ===================
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UIHelper.colorBg);
        contentPanel.add(new PanelWelcome(user), "Welcome");

        buildMenuByRole(sidebarMenu, user);

        mainPanel.add(sidebarWrapper, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(UIHelper.colorMenuHeader);
        footer.setPreferredSize(new Dimension(0, 24));
        footer.add(new JLabel("SIPOT v4.1 - Sistem Informasi Posyandu Terintegrasi  "));
        mainPanel.add(footer, BorderLayout.SOUTH);

        cardLayout.show(contentPanel, "Welcome");
    }

    /** PILAR PBO: POLYMORPHISM - menu berbeda tiap role */
    private void buildMenuByRole(JPanel sidebar, User user) {
        int yPos = 40;
        switch (user.getRole()) {
            case "admin":    buildAdminMenu(sidebar, yPos);          break;
            case "kader":    buildKaderMenu(sidebar, yPos);          break;
            case "bidan":    buildBidanMenu(sidebar, yPos);          break;
            case "orangtua": buildOrangTuaMenu(sidebar, yPos, user); break;
        }
    }
    
// =================== ADMIN MENU ===================
// REVISI: Hapus menu Kematian dari sidebar Admin
private int buildAdminMenu(JPanel sidebar, int y) {
    UIHelper.addSidebarHeader(sidebar, "DATA MASTER", y); y += 30;
    JButton btnKader  = UIHelper.addSidebarButton(sidebar, "Data Kader",         y); y += 35;
    JButton btnBidan  = UIHelper.addSidebarButton(sidebar, "Data Bidan",         y); y += 35;
    JButton btnBalita = UIHelper.addSidebarButton(sidebar, "Data Bayi & Balita", y); y += 35;

    // DIHAPUS: section LAYANAN + tombol Kematian

    UIHelper.addSidebarHeader(sidebar, "INFO", y); y += 30;
    JButton btnJadwal = UIHelper.addSidebarButton(sidebar, "Jadwal Posyandu",    y); y += 35;

    PanelKader  pKader  = new PanelKader(true);
    PanelBidan  pBidan  = new PanelBidan(true);
    PanelBalita pBalita = new PanelBalita(true, currentUser);
    PanelJadwal pJadwal = new PanelJadwal(currentUser, true);

    // DIHAPUS: PanelKematian pKematian dan contentPanel.add(pKematian, "Kematian")

    contentPanel.add(pKader,  "Kader");
    contentPanel.add(pBidan,  "Bidan");
    contentPanel.add(pBalita, "Balita");
    contentPanel.add(pJadwal, "Jadwal");

    btnKader.addActionListener(e  -> { cardLayout.show(contentPanel, "Kader");  pKader.loadData(); });
    btnBidan.addActionListener(e  -> { cardLayout.show(contentPanel, "Bidan");  pBidan.loadData(); });
    btnBalita.addActionListener(e -> { cardLayout.show(contentPanel, "Balita"); pBalita.loadData(); });
    btnJadwal.addActionListener(e -> { cardLayout.show(contentPanel, "Jadwal"); pJadwal.loadData(); });

    return y;
}

    // =================== KADER MENU ===================
    private int buildKaderMenu(JPanel sidebar, int y) {
        UIHelper.addSidebarHeader(sidebar, "MENU KADER", y); y += 30;
        JButton btnBalita    = UIHelper.addSidebarButton(sidebar, "Data Bayi & Balita", y); y += 35;
        JButton btnImunisasi = UIHelper.addSidebarButton(sidebar, "Imunisasi",          y); y += 35;

        PanelBalita    pBalita    = new PanelBalita(false, currentUser);
        PanelImunisasi pImunisasi = new PanelImunisasi(currentUser);

        contentPanel.add(pBalita,    "Balita");
        contentPanel.add(pImunisasi, "Imunisasi");

        btnBalita.addActionListener(e    -> { cardLayout.show(contentPanel, "Balita");    pBalita.loadData(); });
        btnImunisasi.addActionListener(e -> { cardLayout.show(contentPanel, "Imunisasi"); pImunisasi.loadData(); });

        return y;
    }

    // =================== BIDAN MENU ===================
    private int buildBidanMenu(JPanel sidebar, int y) {
        UIHelper.addSidebarHeader(sidebar, "MENU BIDAN", y); y += 30;
        JButton btnLayanan = UIHelper.addSidebarButton(sidebar, "Layanan Bidan", y); y += 35;

        PanelBidan pBidan = new PanelBidan(false);
        contentPanel.add(pBidan, "LayananBidan");
        btnLayanan.addActionListener(e -> { cardLayout.show(contentPanel, "LayananBidan"); pBidan.loadData(); });

        return y;
    }

    // =================== ORANG TUA MENU ===================
    private int buildOrangTuaMenu(JPanel sidebar, int y, User user) {
        UIHelper.addSidebarHeader(sidebar, "MENU ORANG TUA", y); y += 30;
        JButton btnPortal = UIHelper.addSidebarButton(sidebar, "Portal Bayi Saya", y); y += 35;

        PanelOrangTua pOrtu = new PanelOrangTua(user);
        contentPanel.add(pOrtu, "PortalBayi");

        btnPortal.addActionListener(e -> { cardLayout.show(contentPanel, "PortalBayi"); pOrtu.refresh(); });

        return y;
    }
}