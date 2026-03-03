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

    public Task addTask(String description){
        //Validamos que la descripcion no sea nula o vacía
        if(description == null || description.trim().isEmpty()){
            throw new IllegalArgumentException("La descripción de la tarea no puede ser nula o vacía");
        }

        //Creamos una nueva tarea con un ID único, la descripción proporcionada, el estado inicial TODO y la fecha de creación actual
        Task newTask = new Task(
            UUID.randomUUID(),
            description,
            TaskStatus.TODO,
            LocalDateTime.now(),
            LocalDateTime.now()
        );
        //Agregamos la nueva tarea al repositorio y la retornamos
        repository.add(newTask);
        return newTask;
    }

    //Actualizar tarea
    public Task updateTask(UUID id, String description){
        if(description == null || description.trim().isEmpty()){
            throw new IllegalArgumentException("La descripción de la tarea no puede ser nula o vacía");
        }

        //Traemos la tarea existente del repositorio usando su ID
        Task tareaExistente = repository.findById(id);
        if(tareaExistente == null){
            throw new IllegalArgumentException("No se encontró la tarea con el ID proporcionado");
        }
        //Actualizamos la descripción y la fecha de actualización de la tarea existente
        tareaExistente.setDescription(description);
        tareaExistente.setUpdatedAt(LocalDateTime.now());
        //Guardamos la tarea actualizada en el repositorio y la retornamos
        repository.save();
        return tareaExistente;
    }

    //Cambiar estado de tarea
    public Task changeStatus(UUID id, TaskStatus newStatus){
        Task tareaExistente = repository.findById(id);
        if(tareaExistente == null){
            throw new IllegalArgumentException("No se encontró la tarea con el ID proporcionado");
        }
        tareaExistente.setStatus(newStatus);
        tareaExistente.setUpdatedAt(LocalDateTime.now());
        repository.save();
        return tareaExistente;
    }

    //Listar tareas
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

    //Borrar tarea
    public void deleteTask(UUID id){
        Task tareaExistente = repository.findById(id);
        if(tareaExistente == null){
            throw new IllegalArgumentException("No se encontró la tarea con el ID proporcionado");
        }   
        repository.delete(id);
        repository.save();
    
    }
}