package controller;

import java.util.List;

import dao.StudentDao;
import model.Student;

public class StudentController {
    StudentDao dao = new StudentDao();

    public void add(String name, int age) throws Exception {
        dao.insert(new Student(name, age));
    }

    public List<Student> getAll() throws Exception {
        return dao.getAll();
    }

    public void update(int id, String name, int age) throws Exception {
        Student s = new Student(name, age);
        s.setId(id);
        dao.update(s);
    }

    public void delete(int id) throws Exception {
        dao.delete(id);
    }
}