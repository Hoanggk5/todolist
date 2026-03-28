package dao;

import model.Category;
import java.sql.*;
import java.util.*;

import javax.swing.JComboBox;

import db.DBConnection;

public class CategoryDAO {

    public boolean insert(Category c) {
        try (Connection conn = DBConnection.getConn()) {
            String sql = "INSERT INTO Categories(user_id, name, description) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, c.getUserId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Category c) {
        try (Connection conn = DBConnection.getConn()) {
            String sql = "UPDATE Categories SET name=?, description=? WHERE category_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getCategoryId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        try (Connection conn = DBConnection.getConn()) {
            String sql = "DELETE FROM Categories WHERE category_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Category> getAll(int userId) {
        List<Category> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConn()) {
            String sql = "SELECT * FROM Categories WHERE user_id=? ORDER BY category_id ASC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category c = new Category();
                c.setCategoryId(rs.getInt("category_id"));
                c.setUserId(rs.getInt("user_id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}