package view;

import dao.CategoryDAO;
import model.Category;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CategoryForm extends JPanel {

    private int userId;
    private CategoryDAO dao = new CategoryDAO();

    private JTextField txtName, txtDesc;
    private JTable table;
    private DefaultTableModel model;

    public CategoryForm(int userId) {
        this.userId = userId;

        setLayout(new BorderLayout());

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));

        txtName = new JTextField();
        txtDesc = new JTextField();

        form.add(new JLabel("Tên danh mục"));
        form.add(txtName);
        form.add(new JLabel("Mô tả"));
        form.add(txtDesc);

        // ===== BUTTON =====
        JPanel btnPanel = new JPanel();

        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);

        // ===== TABLE =====
        model = new DefaultTableModel(new String[] {
                "ID", "Tên", "Mô tả"
        }, 0);

        table = new JTable(model);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        loadTable();

        // ===== EVENTS =====

        // ADD
        btnAdd.addActionListener(e -> {
            Category c = new Category();
            c.setUserId(userId);
            c.setName(txtName.getText());
            c.setDescription(txtDesc.getText());

            if (dao.insert(c)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
                loadTable();
            }
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1)
                return;

            Category c = new Category();
            c.setCategoryId((int) model.getValueAt(row, 0));
            c.setName(txtName.getText());
            c.setDescription(txtDesc.getText());

            if (dao.update(c)) {
                JOptionPane.showMessageDialog(this, "Sửa thành công!");
                loadTable();
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1)
                return;

            int id = (int) model.getValueAt(row, 0);

            if (dao.delete(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadTable();
            }
        });

        // CLICK ROW → fill form
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                txtName.setText(model.getValueAt(row, 1).toString());
                txtDesc.setText(model.getValueAt(row, 2).toString());
            }
        });
    }

    private void loadTable() {
        model.setRowCount(0);

        for (Category c : dao.getAll(userId)) {
            model.addRow(new Object[] {
                    c.getCategoryId(),
                    c.getName(),
                    c.getDescription()
            });
        }
    }

}