package view;

import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainForm extends JFrame {

    private User user; // Lưu user đang đăng nhập
    private JPanel centerPanel; // Panel trung tâm để thay đổi nội dung

    public MainForm(User user) {
        this.user = user;

        // Cài đặt cơ bản cho Dashboard
        setTitle("Hệ Thống Quản Lý - Xin chào, " + user.getUsername());
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout()); // Sử dụng BorderLayout cho cấu trúc Dashboard

        // ==========================================
        // 1. TẠO SIDEBAR (THANH ĐIỀU HƯỚNG BÊN TRÁI)
        // ==========================================
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setPreferredSize(new Dimension(220, 600));
        sidebarPanel.setBackground(new Color(44, 62, 80)); // Màu xanh đen hiện đại
        sidebarPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 20)); // Căn giữa, khoảng cách dọc 20px

        // Tiêu đề của Sidebar
        JLabel lblLogo = new JLabel("TASK MANAGER");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBorder(new EmptyBorder(10, 0, 20, 0)); // Padding
        sidebarPanel.add(lblLogo);

        // Tạo các nút menu trong Sidebar
        JButton btnTask = createMenuButton("Quản lý Công việc");
        JButton btnCategory = createMenuButton("Quản lý Danh mục");
        JButton btnReport = createMenuButton("Thống kê Báo cáo");
        JButton btnLogout = createMenuButton("Đăng xuất");
        btnLogout.setForeground(new Color(255, 99, 71)); // Nút đăng xuất màu đỏ cam

        // Thêm các nút vào Sidebar
        sidebarPanel.add(btnTask);
        sidebarPanel.add(btnCategory);
        sidebarPanel.add(btnReport);
        sidebarPanel.add(btnLogout);

        // ==========================================
        // 2. TẠO KHU VỰC TRUNG TÂM (MAIN CONTENT)
        // ==========================================
        centerPanel = new JPanel();
        centerPanel.setBackground(new Color(240, 248, 255)); // Màu nền sáng
        centerPanel.setLayout(new BorderLayout());

        add(sidebarPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);

        btnTask.addActionListener(e -> {
            centerPanel.removeAll();
            centerPanel.add(new TaskForm(user.getUserId()), BorderLayout.CENTER);
            centerPanel.revalidate();
            centerPanel.repaint();
        });
        btnCategory.addActionListener(e -> {
            centerPanel.removeAll();
            centerPanel.add(new CategoryForm(user.getUserId()), BorderLayout.CENTER);
            centerPanel.revalidate();
            centerPanel.repaint();
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginForm(); // Mở lại form đăng nhập
                dispose(); // Đóng Dashboard
            }
        });

        setVisible(true);
    }

    // Hàm tiện ích để tạo nút menu đẹp và đồng bộ
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(Color.WHITE); // Chữ màu trắng
        btn.setBackground(new Color(44, 62, 80)); // Nền trùng với Sidebar
        btn.setFocusPainted(false); // Bỏ viền nét đứt khi click
        btn.setBorderPainted(false); // Bỏ viền nút
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Đổi con trỏ chuột

        // Hiệu ứng đổi màu khi rê chuột vào (Hover effect)
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 73, 94)); // Sáng lên một chút
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(44, 62, 80)); // Trở về như cũ
            }
        });

        return btn;
    }
}