package re.minitestss10.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.minitestss10.model.dto.TaskItemCreateDTO;
import re.minitestss10.repository.TaskRepository;
import re.minitestss10.service.TaskService;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;

    @GetMapping
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskService.getTasks());
        return "task-list";
    }

    @GetMapping("/add")
    public String addTask(Model model) {
        return "task-form";
    }

    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("task")TaskItemCreateDTO taskItemCreateDTO,
                          BindingResult bindingResult){
        return "redirect:/tasks";
    }
}