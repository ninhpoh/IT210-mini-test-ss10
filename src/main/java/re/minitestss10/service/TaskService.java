package re.minitestss10.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.minitestss10.model.entity.TaskItem;
import re.minitestss10.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public List<TaskItem> getTasks() {
        return taskRepository.findAllTasks();
    }
}