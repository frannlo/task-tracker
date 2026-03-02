package tasktracker.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import tasktracker.model.Task;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TaskRepository {
    private final String FILE_PATH = "tasks.json"; // Ruta del archivo JSON
    private List<Task> tasks; // Lista de tareas (Objeto Task)
    private ObjectMapper objectMapper; // Para manejar JSON)

    public TaskRepository() {
        this.tasks = new ArrayList<>();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule()); // Para que Jackson entienda LocalDateTime
        load(); // Carga las tareas automáticamente al iniciar la aplicación
    }

    public void load() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            try {
                tasks = objectMapper.readValue(file, new TypeReference<List<Task>>() {});
            } catch (IOException e) {
                System.out.println("Error al leer el archivo JSON: " + e.getMessage());
            }
        }
    }

    public void save(){
        //Guardar la lista de tareas en el archivo JSON
        try{
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), tasks);
        } catch (IOException e){
            System.out.println("Error al guardar la tarea: " + e.getMessage()); 
        }
        
    }

    public List<Task> findAll(){
        return tasks;

    }

    public Task findById(UUID id){
        for(Task task : tasks){
            if(task.getId().equals(id)){
                return task;
            }
        }
        return null; // Si no se encuentra la tarea, devuelve null
    }

    // Agrega una tarea nueva y actualiza el archivo
    public void add(Task task) {
        tasks.add(task);
        save();
    }

    // Borra una tarea y actualiza el archivo
    public void delete(UUID id) {
        tasks.removeIf(task -> task.getId().equals(id));
        save();
    }
}
