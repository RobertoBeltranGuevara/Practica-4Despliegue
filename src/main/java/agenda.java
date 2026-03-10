import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<String> tareas = new ArrayList<>();
    private List<Boolean> completadas = new ArrayList<>();

    public void agregarTarea(String tarea) {
        tareas.add(tarea);
        completadas.add(false);
    }

    public void marcarCompletada(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            completadas.set(indice, true);
        }
    }

    public List<String> listarTareas() {
        return tareas;
    }

    public boolean estaCompletada(int indice) {
        return completadas.get(indice);
    }
}
