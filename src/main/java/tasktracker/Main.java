package tasktracker;

import tasktracker.cli.ConsoleCLI;
import tasktracker.repository.TaskRepository;
import tasktracker.service.TaskService;

public class Main {
    public static void main(String[] args) {
        // 1. Iniciamos la base de datos (el archivo JSON)
        TaskRepository repository = new TaskRepository();
        
        // 2. Iniciamos la lógica de negocio pasándole la base de datos
        TaskService service = new TaskService(repository);
        
        // 3. Iniciamos la interfaz de usuario pasándole la lógica
        ConsoleCLI cli = new ConsoleCLI(service);

        // 4. Ejecutamos el programa con los argumentos de la consola
        cli.parseArgs(args);
        cli.execute();
    }
}