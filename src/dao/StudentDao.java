package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.Student;

public class StudentDao {
    // INSERT
    public void insert(Student s) throws Exception {
        Connection conn = DBConnection.getConn();

        String sql = "INSERT INTO student(name, age) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setInt(2, s.getAge());

        ps.executeUpdate();
        conn.close();
    }

    // SELECT ALL
    public List<Student> getAll() throws Exception {
        List<Student> list = new ArrayList<>();

        Connection conn = DBConnection.getConn();
        String sql = "SELECT * FROM student";
        Statement st = conn.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setAge(rs.getInt("age"));

            list.add(s);
        }

        conn.close();
        return list;
    }

    // UPDATE
    public void update(Student s) throws Exception {
        Connection conn = DBConnection.getConn();

        String sql = "UPDATE student SET name=?, age=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setInt(2, s.getAge());
        ps.setInt(3, s.getId());

        ps.executeUpdate();
        conn.close();
    }

    // DELETE
    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConn();

        String sql = "DELETE FROM student WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();
        conn.close();
    }
}
