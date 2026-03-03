package tasktracker.service;

import tasktracker.model.Task;
import tasktracker.model.TaskStatus;
import tasktracker.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class TaskService {
    
    // El servicio necesita comunicarse con el repositorio, así que lo inyectamos a través del constructor
    //Es final porque no queremos que cambie después de la creación del servicio
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // 1. Agregar tarea
    public Task addTask(String description) {
        // Validación: No permitir descripciones vacías
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: La descripción de la tarea no puede estar vacía.");
        }

        // Se autogenera el ID, el estado inicial (TODO) y las fechas
        Task newTask = new Task(
            UUID.randomUUID(),
            description,
            TaskStatus.TODO,
            LocalDateTime.now(),
            LocalDateTime.now()
        );

        repository.add(newTask);
        return newTask;
    }

    // 2. Actualizar tarea
    public Task updateTask(UUID id, String newDescription) {
        if (newDescription == null || newDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: La nueva descripción no puede estar vacía.");
        }

        Task task = repository.findById(id);
        // Validación: No permitir IDs que no existen
        if (task == null) {
            throw new IllegalArgumentException("Error: No se encontró ninguna tarea con el ID " + id);
        }

        task.setDescription(newDescription);
        task.setUpdatedAt(LocalDateTime.now()); // Actualizamos la fecha de modificación
        repository.save(); 

        return task;
    }

    // 3. Cambiar estado
    public Task changeStatus(UUID id, TaskStatus newStatus) {
        Task task = repository.findById(id);
        if (task == null) {
            throw new IllegalArgumentException("Error: No se encontró ninguna tarea con el ID " + id);
        }

        task.setStatus(newStatus);
        task.setUpdatedAt(LocalDateTime.now());
        repository.save();

        return task;
    }

    // 4. Listar tareas (con filtro opcional)
    public List<Task> listTasks(TaskStatus statusFilter) {
        List<Task> allTasks = repository.findAll();
        
        // Si no hay filtro, devolvemos todas
        if (statusFilter == null) {
            return allTasks;
        }

        // Si hay filtro, usamos Streams de Java para devolver solo las que coinciden
        return allTasks.stream()
            .filter(task -> task.getStatus() == statusFilter)
            .collect(Collectors.toList());
    }

    // 5. Borrar tarea (Delega al repositorio tras validar)
    public void deleteTask(UUID id) {
        Task task = repository.findById(id);
        if (task == null) {
            throw new IllegalArgumentException("Error: No se encontró ninguna tarea con el ID " + id);
        }
        repository.delete(id);
    }
}