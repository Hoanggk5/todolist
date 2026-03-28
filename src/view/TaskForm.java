package view;

import com.toedter.calendar.JDateChooser;

import controller.TaskController;
import dao.CategoryDAO;
import dao.TaskDAO;
import model.Category;
import model.Task;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import java.util.Date;
import com.github.lgooddatepicker.components.DateTimePicker;
import java.time.LocalDateTime;

public class TaskForm extends JPanel {

        private int currentUserId; // ⭐ user đang login
        private TaskDAO taskDAO = new TaskDAO();

        public TaskForm(int userId) {

                this.currentUserId = userId;

                setLayout(new BorderLayout());
                setBackground(new Color(240, 248, 255));

                // ===== TITLE =====
                JLabel title = new JLabel("QUẢN LÝ CÔNG VIỆC", SwingConstants.CENTER);
                title.setFont(new Font("Segoe UI", Font.BOLD, 22));
                add(title, BorderLayout.NORTH);

                // ===== FORM =====
                JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
                formPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

                JTextField txtTitle = new JTextField();
                JTextField txtDesc = new JTextField();

                // ⭐ Category đúng DB
                JComboBox<Category> cbCategory = new JComboBox<>();
                loadCategory(cbCategory);

                // ⭐ Date
                // JDateChooser txtDueDate = new JDateChooser();
                // JDateChooser txtStartTime = new JDateChooser();
                // JDateChooser txtEndTime = new JDateChooser();
                DateTimePicker txtDueDate = new DateTimePicker();
                DateTimePicker txtStartTime = new DateTimePicker();
                // DateTimePicker txtEndTime = new DateTimePicker();

                // ⭐ Status đúng DB
                JComboBox<String> cbStatus = new JComboBox<>(new String[] {
                                "1-Pending", "2-In Progress", "3-Done"
                });

                // ⭐ Priority đúng DB
                JComboBox<String> cbPriority = new JComboBox<>(new String[] {
                                "1-Low", "2-Medium", "3-High"
                });

                // UI
                formPanel.add(new JLabel("Title"));
                formPanel.add(new JLabel("Description"));
                formPanel.add(new JLabel("Due Date"));
                formPanel.add(new JLabel("Category"));

                formPanel.add(txtTitle);
                formPanel.add(txtDesc);
                formPanel.add(txtDueDate);
                formPanel.add(cbCategory);

                formPanel.add(new JLabel("Start Time"));
                formPanel.add(new JLabel("End Time"));
                formPanel.add(new JLabel("Status"));
                formPanel.add(new JLabel("Priority"));

                formPanel.add(txtStartTime);
                // formPanel.add(txtEndTime);
                formPanel.add(cbStatus);
                formPanel.add(cbPriority);

                // ===== BUTTON =====
                JPanel btnPanel = new JPanel();
                JButton btnAdd = new JButton("Add");
                JButton btnDelete = new JButton("Delete");
                JButton btnUpdate = new JButton("Update");
                JButton btnCleaer = new JButton("Clear");
                btnPanel.add(btnAdd);
                btnPanel.add(btnDelete);
                btnPanel.add(btnUpdate);
                btnPanel.add(btnCleaer);

                JPanel top = new JPanel(new BorderLayout());
                top.add(formPanel, BorderLayout.NORTH);
                top.add(btnPanel, BorderLayout.CENTER);

                // ===== TABLE =====
                String[] cols = {
                                "ID", "Title", "Description", "Category",
                                "Due", "Start", "End",
                                "Status", "Priority"
                };

                DefaultTableModel model = new DefaultTableModel(cols, 0);
                JTable table = new JTable(model);

                JScrollPane scroll = new JScrollPane(table);

                add(top, BorderLayout.NORTH);
                add(scroll, BorderLayout.CENTER);
                loadTable(model);

                // ===== ADD =====
                btnAdd.addActionListener(e -> {
                        Task t = new Task();

                        // ===== CATEGORY =====
                        Category selected = (Category) cbCategory.getSelectedItem();

                        if (selected != null) {
                                t.setCategoryId(selected.getCategoryId());
                        } else {
                                t.setCategoryId(null); // nếu cho phép null
                        }

                        // ===== USER =====
                        t.setUserId(currentUserId);

                        // ===== TEXT =====
                        t.setTitle(txtTitle.getText());
                        t.setDescription(txtDesc.getText());

                        // ===== STATUS & PRIORITY =====
                        t.setStatusId(cbStatus.getSelectedIndex() + 1);
                        t.setPriorityId(cbPriority.getSelectedIndex() + 1);

                        // ===== DATE =====
                        // t.setDueDate(toTimestamp(txtDueDate.getDate()));
                        // t.setStartTime(toTimestamp(txtStartTime.getDate()));
                        // t.setEndTime(toTimestamp(txtEndTime.getDate()));
                        // ===== DATE TIME =====
                        LocalDateTime due = txtDueDate.getDateTimeStrict();
                        LocalDateTime start = txtStartTime.getDateTimeStrict();
                        // LocalDateTime end = txtEndTime.getDateTimeStrict();

                        // convert sang Timestamp
                        Timestamp dueTime = (due != null) ? Timestamp.valueOf(due) : null;
                        Timestamp startTime = (start != null) ? Timestamp.valueOf(start) : null;
                        // Timestamp endTime = (end != null) ? Timestamp.valueOf(end) : null;

                        // ===== VALIDATE =====
                        // if (startTime != null && endTime != null && endTime.before(startTime)) {
                        // JOptionPane.showMessageDialog(this, "End phải sau Start!");
                        // return;
                        // }

                        // set vào task
                        t.setDueDate(dueTime);
                        t.setStartTime(startTime);
                        // t.setEndTime(endTime);

                        // ===== INSERT DB =====
                        TaskController controller = new TaskController();

                        boolean ok = controller.addTask(t);
                        if (ok) {
                                JOptionPane.showMessageDialog(this, "Thêm thành công!");
                                loadTable(model);
                        } else {
                                JOptionPane.showMessageDialog(this, "Thêm thất bại!");
                        }
                });

                // ===== DELETE =====
                // btnDelete.addActionListener(e -> {
                // int row = table.getSelectedRow();

                // if (row == -1)
                // return;

                // int id = (int) model.getValueAt(row, 0);

                // // taskDAO.delete(id);
                // loadTable(model);
                // });

                // // load data
                // loadTable(model);
        }

        // ===== LOAD TABLE =====
        private void loadTable(DefaultTableModel model) {
                model.setRowCount(0);

                for (Task t : taskDAO.getAll(currentUserId)) {
                        model.addRow(new Object[] {
                                        t.getTaskId(),
                                        t.getTitle(),
                                        t.getDescription(),
                                        t.getCategoryId(),
                                        t.getDueDate(),
                                        t.getStartTime(),
                                        t.getEndTime(),
                                        t.getStatusId(),
                                        t.getPriorityId()
                        });
                }
        }

        // ===== CONVERT DATE =====
        private Timestamp toTimestamp(Date d) {
                if (d == null)
                        return null;
                return new Timestamp(d.getTime());
        }

        private void loadCategory(JComboBox<Category> cb) {
                cb.removeAllItems();

                for (Category c : new CategoryDAO().getAll(currentUserId)) {
                        cb.addItem(c);
                }
        }
}