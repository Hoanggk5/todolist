package dao;

import model.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;

public class TaskDAO {

    // ===== INSERT =====
    public boolean insert(Task t) {
        try (Connection conn = DBConnection.getConn()) {

            String sql = "INSERT INTO Tasks(user_id, category_id, title, description, status_id, priority_id, due_date, start_time, end_time) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, t.getUserId());

            if (t.getCategoryId() != null) {
                ps.setInt(2, t.getCategoryId());
            } else {
                ps.setNull(2, Types.INTEGER);
            }

            ps.setString(3, t.getTitle());
            ps.setString(4, t.getDescription());
            ps.setInt(5, t.getStatusId());
            ps.setInt(6, t.getPriorityId());

            ps.setTimestamp(7, t.getDueDate());
            ps.setTimestamp(8, t.getStartTime());
            ps.setTimestamp(9, t.getEndTime());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== UPDATE =====
    public boolean update(Task t) {
        try (Connection conn = DBConnection.getConn()) {

            String sql = "UPDATE Tasks SET category_id=?, title=?, description=?, status_id=?, priority_id=?, due_date=?, start_time=?, end_time=? WHERE task_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            if (t.getCategoryId() != null) {
                ps.setInt(1, t.getCategoryId());
            } else {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setString(2, t.getTitle());
            ps.setString(3, t.getDescription());
            ps.setInt(4, t.getStatusId());
            ps.setInt(5, t.getPriorityId());

            ps.setTimestamp(6, t.getDueDate());
            ps.setTimestamp(7, t.getStartTime());
            ps.setTimestamp(8, t.getEndTime());

            ps.setInt(9, t.getTaskId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== DELETE =====
    public boolean delete(int id) {
        try (Connection conn = DBConnection.getConn()) {
            String sql = "DELETE FROM Tasks WHERE task_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== GET ALL =====
    public List<Task> getAll(int userId) {
        List<Task> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConn()) {

            String sql = "SELECT * FROM Tasks WHERE user_id=? ORDER BY task_id ASC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Task t = new Task();

                t.setTaskId(rs.getInt("task_id"));
                t.setUserId(rs.getInt("user_id"));
                t.setCategoryId((Integer) rs.getObject("category_id"));

                t.setTitle(rs.getString("title"));
                t.setDescription(rs.getString("description"));

                t.setStatusId(rs.getInt("status_id"));
                t.setPriorityId(rs.getInt("priority_id"));

                t.setDueDate(rs.getTimestamp("due_date"));
                t.setStartTime(rs.getTimestamp("start_time"));
                t.setEndTime(rs.getTimestamp("end_time"));

                t.setCreatedAt(rs.getTimestamp("created_at"));
                t.setUpdatedAt(rs.getTimestamp("updated_at"));

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}