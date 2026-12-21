package cl.llanquihuetour.data;

import cl.llanquihuetour.model.Registrable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Gestiona las entidades en la ArrayList polimorfica.
public class GestorEntidades {
    private final List<Registrable> entidades = new ArrayList<>();
    private final Map<String, Registrable> indicePorId = new HashMap<>();

    public void agregar(Registrable entidad) {
        if (entidad != null) {
            entidad.registrar();
            entidades.add(entidad);
            indicePorId.put(entidad.getId().toLowerCase(), entidad);
        }
    }

    public List<Registrable> listar() {
        return Collections.unmodifiableList(entidades);
    }

    public Optional<Registrable> buscarPorId(String id) {
        if (id == null || id.isBlank()) return Optional.empty();
        return Optional.ofNullable(indicePorId.get(id.trim().toLowerCase()));
    }

    public <T extends Registrable> List<T> filtrarPorTipo(Class<T> tipo) {
        List<T> resultado = new ArrayList<>();
        for (Registrable entidad : entidades) {
            if (tipo.isInstance(entidad)) {
                resultado.add(tipo.cast(entidad));
            }
        }
        return resultado;
    }

    public int cantidad() { return entidades.size(); }

    public void limpiar() {
        entidades.clear();
        indicePorId.clear();
    }
}