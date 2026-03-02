package tasktracker.cli;

public class ConsoleCLI {
    
    private String[] args;

    // Método para recibir los argumentos de la consola
    public void parseArgs(String[] args) {
        this.args = args;
    }

    // Método que ejecuta la lógica según el comando
    public void execute() {
        if (args == null || args.length == 0) {
            System.out.println("Error: No se ingresó ningún comando.");
            System.out.println("Comandos disponibles: add, update, delete, mark-in-progress, mark-done, list");
            return;
        }

        String command = args[0]; // El primer argumento es siempre el comando (ej: "add")

        switch (command) {
            case "add":
                // Aquí llamaremos al TaskService para agregar
                System.out.println("Has seleccionado: Agregar tarea");
                break;
            case "update":
                System.out.println("Has seleccionado: Actualizar tarea");
                break;
            case "delete":
                System.out.println("Has seleccionado: Borrar tarea");
                break;
            case "mark-in-progress":
                System.out.println("Has seleccionado: Marcar tarea en progreso");
                break;
            case "mark-done":
                System.out.println("Has seleccionado: Marcar tarea como completada");
                break;
            case "list":
                System.out.println("Has seleccionado: Listar tareas");
                break;
            default:
                System.out.println("Comando no reconocido: " + command);
        }
    }
}