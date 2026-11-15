package teccr.justdoitcloud.service;

import org.springframework.stereotype.Service;
import teccr.justdoitcloud.data.Task;
import teccr.justdoitcloud.data.User;
import teccr.justdoitcloud.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getTasksForUser(User user) {
        return taskRepository.findByUserId(user.getId());
    }

    public void addTaskToUser(User user, Task task) {
        task.setUserId(user.getId());
        taskRepository.save(task);
    }

    public void siguienteTask(Long taskId){
        Task tarea = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Id equivocado"));
        Task.Status nuevo = tarea.getStatus().avanzar();

        tarea.setStatus(nuevo);
        taskRepository.save(tarea);

    }
}
