package ec.edu.taller;

import java.util.LinkedList;
import java.util.Queue;
import java.util.List;

public class GestorIncidentes {
    private Queue<IncidenteSeguridad> cola;
    private int capacidadMaxima;

    public GestorIncidentes(int capacidadMaxima) {
        this.cola = new LinkedList<>();
        this.capacidadMaxima = capacidadMaxima;
    }

    public boolean registrarIncidente(IncidenteSeguridad incidente) {
        if (incidente == null || incidente.getCodigo() == null || incidente.getCodigo().isEmpty()) return false;
        if (existeIncidente(incidente.getCodigo())) return false;
        if (cola.size() >= capacidadMaxima) return false;

        return cola.offer(incidente);
    }

    public boolean existeIncidente(String codigo) {
        if (codigo == null || codigo.isEmpty()) return false;
        return cola.stream().anyMatch(i -> i.getCodigo().equals(codigo));
    }

    public IncidenteSeguridad consultarSiguienteIncidente() {
        return cola.peek(); // No elimina
    }

    public IncidenteSeguridad atenderSiguienteIncidente() {
        IncidenteSeguridad atendido = cola.poll(); // Elimina
        if (atendido != null) {
            atendido.setEstado("ATENDIDO");
        }
        return atendido;
    }

    public int contarIncidentesPendientes() {
        return cola.size();
    }

    public int consultarEspaciosDisponibles() {
        return capacidadMaxima - cola.size();
    }

    public List<IncidenteSeguridad> listarIncidentes() {
        return new LinkedList<>(cola); // Retorna copia para no vaciar original
    }
}

