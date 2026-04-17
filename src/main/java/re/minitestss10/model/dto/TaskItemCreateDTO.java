package re.minitestss10.model.dto;

import jakarta.validation.constraints.NotBlank;
import jdk.jfr.Timestamp;

import java.time.LocalDate;

public class TaskItemCreateDTO {
    @NotBlank(message = "ID is required")
    private String id;

    @NotBlank(message = "Title is required")
    private String title;

    private LocalDate deadline;

    private String priority;

    public TaskItemCreateDTO() {
    }

    public TaskItemCreateDTO(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
