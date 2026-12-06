package views;

import controlers.DataStore;
import models.User;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

/**
 * LoginFrame: Halaman login SIPOT.
 * REVISI FINAL:
 * - Tata letak (Layout) disesuaikan agar presisi, simetris, dan rapi di tengah.
 * - Tombol MASUK dan BATAL sejajar sempurna dengan formPanel di atasnya.
 * - Sistem load gambar otomatis mendeteksi .jpg, .jpeg, atau .png di C:\logo_sipot\.
 */
public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cbRole;

    public LoginFrame() {
        setTitle("Login SIPOT - Posyandu Bougenville 2");
        setSize(500, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // =====================================================
        // 1. HEADER PANEL
        // =====================================================
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UIHelper.colorHeader);
        headerPanel.setPreferredSize(new Dimension(500, 80));
        JLabel lblHeader = new JLabel(
                "<html><center><b>SIPOT</b><br>"
                + "<span style='font-size:12px;font-weight:normal;'>"
                + "Sistem Informasi Posyandu Terintegrasi<br>"
                + "Posyandu Bougenville 2</span></center></html>",
                SwingConstants.CENTER);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 18));
        lblHeader.setForeground(Color.WHITE);
        headerPanel.add(lblHeader, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // =====================================================
        // 2. CENTER PANEL
        // =====================================================
        JPanel centerPanel = new JPanel(null);
        centerPanel.setBackground(UIHelper.colorBg);
        centerPanel.setPreferredSize(new Dimension(500, 450));

        // --- Bagian LOGO (Presisi di Tengah) ---
        JLabel lblLogo = new JLabel();
        try {
            String folderPath = "C:\\logo_sipot\\";
            java.io.File fileJpg = new java.io.File(folderPath + "logo.jpg");
            java.io.File fileJpeg = new java.io.File(folderPath + "logo.jpeg");
            java.io.File filePng = new java.io.File(folderPath + "logo.png");
            
            String pathFix = "";
            if (fileJpg.exists()) {
                pathFix = fileJpg.getAbsolutePath();
            } else if (fileJpeg.exists()) {
                pathFix = fileJpeg.getAbsolutePath();
            } else if (filePng.exists()) {
                pathFix = filePng.getAbsolutePath();
            }

            if (!pathFix.isEmpty()) {
                ImageIcon iconAwal = new ImageIcon(pathFix);
                Image img = iconAwal.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
                lblLogo.setIcon(new ImageIcon(img));
                lblLogo.setText(""); 
            } else {
                lblLogo.setText("C:\\logo_sipot\\logo");
                lblLogo.setFont(new Font("Arial", Font.BOLD, 11));
                lblLogo.setForeground(Color.RED);
                lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
            }
        } catch (Exception e) {
            lblLogo.setText("Error Load Gambar");
            lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        }
        lblLogo.setBounds(195, 15, 110, 110); 
        centerPanel.add(lblLogo);

        // --- Bagian FORM PANEL (Lebar 390, Simetris X=55) ---
        JPanel formPanel = new JPanel(null);
        formPanel.setBounds(55, 135, 390, 175); 
        formPanel.setBackground(UIHelper.colorPeach);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.colorPurpleLight, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        // Input: Role / Akses
        JLabel lblRole = new JLabel("Bagian / Akses");
        lblRole.setFont(UIHelper.fontBold); 
        lblRole.setBounds(20, 18, 115, 28); 
        formPanel.add(lblRole);
        
        String[] roles = {"Admin", "Bidan", "Kader", "Orang Tua"};
        cbRole = new JComboBox<>(roles);
        cbRole.setBounds(140, 18, 220, 28); 
        cbRole.setFont(UIHelper.fontLabel); 
        formPanel.add(cbRole);

        // Input: Username
        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(UIHelper.fontBold); 
        lblUser.setBounds(20, 63, 115, 28); 
        formPanel.add(lblUser);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(140, 63, 220, 28); 
        txtUsername.setFont(UIHelper.fontLabel); 
        formPanel.add(txtUsername);

        // Input: Password
        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(UIHelper.fontBold); 
        lblPass.setBounds(20, 108, 115, 28); 
        formPanel.add(lblPass);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(140, 108, 220, 28); 
        txtPassword.setFont(UIHelper.fontLabel); 
        formPanel.add(txtPassword);

        centerPanel.add(formPanel);

        // --- Bagian TOMBOL (Sejajar Sempurna dengan Batas Form) ---
        // Tombol MASUK
        JButton btnLogin = new JButton("MASUK");
        btnLogin.setUI(new BasicButtonUI()); 
        btnLogin.setBounds(55, 325, 180, 42); 
        btnLogin.setBackground(new Color(130, 80, 190));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.setContentAreaFilled(true);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBorder(BorderFactory.createLineBorder(new Color(100, 50, 160), 2));
        centerPanel.add(btnLogin);

        // Tombol BATAL
        JButton btnBatal = new JButton("BATAL");
        btnBatal.setUI(new BasicButtonUI()); 
        btnBatal.setBounds(265, 325, 180, 42); 
        btnBatal.setBackground(new Color(210, 70, 70));
        btnBatal.setForeground(Color.WHITE);
        btnBatal.setFont(new Font("Arial", Font.BOLD, 13));
        btnBatal.setFocusPainted(false);
        btnBatal.setOpaque(true);
        btnBatal.setContentAreaFilled(true);
        btnBatal.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBatal.setBorder(BorderFactory.createLineBorder(new Color(180, 40, 40), 2));
        centerPanel.add(btnBatal);

        add(centerPanel, BorderLayout.CENTER);

        // =====================================================
        // 3. FOOTER PANEL
        // =====================================================
        JPanel footer = new JPanel();
        footer.setBackground(UIHelper.colorMenuHeader);
        footer.setPreferredSize(new Dimension(0, 28));
        JLabel lblFooter = new JLabel("© 2026 Sistem Informasi Posyandu Terintegrasi");
        lblFooter.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.add(lblFooter);
        add(footer, BorderLayout.SOUTH);

        // Event Listeners
        btnLogin.addActionListener(e -> prosesLogin());
        btnBatal.addActionListener(e -> System.exit(0));
        txtPassword.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String selectedRole = cbRole.getSelectedItem().toString();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User userValid = DataStore.login(username, password);

        if (userValid != null) {
            String roleUser    = userValid.getRole();
            String selectedNorm = selectedRole.equals("Orang Tua") ? "orangtua" : selectedRole.toLowerCase();

            if (!roleUser.equals(selectedNorm)) {
                JOptionPane.showMessageDialog(this,
                    "Pilihan Bagian tidak sesuai!\nAkun ini terdaftar sebagai: "
                    + userValid.getRoleInfo(), "Login Gagal", JOptionPane.WARNING_MESSAGE);
                txtPassword.setText("");
                return;
            }

            new DashboardFrame(userValid).setVisible(true);
            dispose();

        } else {
            JOptionPane.showMessageDialog(this,
                "Username atau Password Salah!\nPastikan username dan password sudah benar.",
                "Login Gagal", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
        }
    }
}