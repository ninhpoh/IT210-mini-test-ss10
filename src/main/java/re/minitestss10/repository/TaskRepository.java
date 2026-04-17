package re.minitestss10.repository;

import org.springframework.stereotype.Repository;
import re.minitestss10.model.entity.TaskItem;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<TaskItem> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.add(new TaskItem("T01", "Task 1", null,"LOW"));
        tasks.add(new TaskItem("T02", "Task 2", null,"HIGH"));
        tasks.add(new TaskItem("T03", "Task 3", null,"MEDIUM"));
        tasks.add(new TaskItem("T04", "Task 4", null,"LOW"));
    }

    public List<TaskItem> findAllTasks() {
        return tasks;
    }
}