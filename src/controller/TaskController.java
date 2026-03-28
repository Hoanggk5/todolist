package controller;

import dao.TaskDAO;
import model.Task;

import java.util.List;

public class TaskController {

    private TaskDAO dao = new TaskDAO();

    public boolean addTask(Task t) {
        return dao.insert(t);
    }

    public boolean updateTask(Task t) {
        return dao.update(t);
    }

    public boolean deleteTask(int id) {
        return dao.delete(id);
    }

    public List<Task> getAllTask(int userId) {
        return dao.getAll(userId);
    }
}