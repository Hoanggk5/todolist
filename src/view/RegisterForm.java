package view;

import controller.AuthController;
import model.User;
import ulti.PasswordUtil;

import javax.swing.*;
import java.awt.*;

public class RegisterForm extends JFrame {

    public RegisterForm() {
        setTitle("Register");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2));

        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JTextField txtEmail = new JTextField();
        JTextField txtName = new JTextField();

        JButton btnRegister = new JButton("Register");

        add(new JLabel("Username"));
        add(txtUser);

        add(new JLabel("Password"));
        add(txtPass);

        add(new JLabel("Email"));
        add(txtEmail);

        add(new JLabel("Full Name"));
        add(txtName);

        add(new JLabel(""));
        add(btnRegister);

        AuthController controller = new AuthController();

        btnRegister.addActionListener(e -> {

            User u = new User();
            String hashPassword = PasswordUtil.hash(new String(txtPass.getPassword()));

            u.setUsername(txtUser.getText());
            u.setPassword(hashPassword);
            u.setEmail(txtEmail.getText());
            u.setFullName(txtName.getText());

            boolean ok = controller.register(u);

            if (ok) {
                JOptionPane.showMessageDialog(this, "Đăng ký thành công!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Đăng ký thất bại ");
            }
        });

        setLocationRelativeTo(null);
    }
}