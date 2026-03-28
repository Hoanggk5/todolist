package view;

import controller.AuthController;
import model.User;
import ulti.PasswordUtil;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    public LoginForm() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(new GridLayout(4, 2));

        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();

        JButton btnLogin = new JButton("Login");
        JButton btnRegister = new JButton("Register");

        add(new JLabel("Username"));
        add(txtUser);

        add(new JLabel("Password"));
        add(txtPass);

        add(btnLogin);
        add(btnRegister);

        AuthController controller = new AuthController();

        // LOGIN
        btnLogin.addActionListener(e -> {
            String hashPassword = PasswordUtil.hash(new String(txtPass.getPassword()));
            User user = controller.login(
                    txtUser.getText(),
                    hashPassword);

            if (user != null) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
                new MainForm(user);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Sai tài khoản!");
            }
        });

        // CHUYỂN QUA REGISTER
        btnRegister.addActionListener(e -> {
            new RegisterForm().setVisible(true);
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}