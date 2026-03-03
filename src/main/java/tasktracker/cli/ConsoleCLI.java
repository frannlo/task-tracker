package tasktracker.cli;

import tasktracker.model.Task;
import tasktracker.model.TaskStatus;
import tasktracker.service.TaskService;

import java.util.List;
import java.util.UUID;

public class ConsoleCLI {
    
    private final TaskService taskService;
    private String[] args;

    // Inyectamos el servicio por el constructor
    public ConsoleCLI(TaskService taskService) {
        this.taskService = taskService;
    }

    public void parseArgs(String[] args) {
        this.args = args;
    }

    public void execute() {
        if (args == null || args.length == 0) {
            System.out.println("Error: Faltan argumentos.");
            System.out.println("Comandos: add, update, delete, mark-in-progress, mark-done, list");
            return;
        }

        String command = args[0].toLowerCase();

        try {
            switch (command) {
                case "add": //
                    if (args.length < 2) throw new IllegalArgumentException("Uso: add \"Descripción de la tarea\"");
                    Task newTask = taskService.addTask(args[1]);
                    System.out.println("Tarea agregada con éxito (ID: " + newTask.getId() + ")");
                    break;

                case "update": //
                    if (args.length < 3) throw new IllegalArgumentException("Uso: update <id> \"Nueva descripción\"");
                    taskService.updateTask(UUID.fromString(args[1]), args[2]);
                    System.out.println("Tarea actualizada con éxito.");
                    break;

                case "delete": //
                    if (args.length < 2) throw new IllegalArgumentException("Uso: delete <id>");
                    taskService.deleteTask(UUID.fromString(args[1]));
                    System.out.println("Tarea eliminada con éxito.");
                    break;

                case "mark-in-progress": //
                    if (args.length < 2) throw new IllegalArgumentException("Uso: mark-in-progress <id>");
                    taskService.changeStatus(UUID.fromString(args[1]), TaskStatus.IN_PROGRESS);
                    System.out.println("Tarea marcada como IN_PROGRESS.");
                    break;

                case "mark-done": //
                    if (args.length < 2) throw new IllegalArgumentException("Uso: mark-done <id>");
                    taskService.changeStatus(UUID.fromString(args[1]), TaskStatus.DONE);
                    System.out.println("Tarea marcada como DONE.");
                    break;

                case "list": //
                    TaskStatus filter = null;
                    if (args.length > 1) {
                        // Si el usuario escribe "list done" o "list todo"
                        filter = TaskStatus.valueOf(args[1].toUpperCase());
                    }
                    List<Task> tasks = taskService.listTasks(filter);
                    if (tasks.isEmpty()) {
                        System.out.println("No hay tareas para mostrar.");
                    } else {
                        tasks.forEach(t -> System.out.println(t.getId() + " | " + t.getStatus() + " | " + t.getDescription()));
                    }
                    break;

                default:
                    System.out.println("Comando no reconocido: " + command);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}