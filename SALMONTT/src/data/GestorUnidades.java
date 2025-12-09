package data;

import model.CentroCultivo;
import model.PlantaProceso;
import model.UnidadOperativa;

import java.util.ArrayList;
import java.util.List;

// Clase que crea una lista polimórfica de unidades operativas
public class GestorUnidades {

    // OJO: el nombre del método DEBE ser exactamente este
    public List<UnidadOperativa> crearUnidadesDemo() {

        List<UnidadOperativa> unidades = new ArrayList<>();

        // Centros de cultivo
        unidades.add(new CentroCultivo("Centro Isla Huapi", "Calbuco", 1200));
        unidades.add(new CentroCultivo("Centro Canal Chacao", "Ancud", 2100));

        // Plantas de proceso
        unidades.add(new PlantaProceso("Planta Quellón", "Quellón", 2500));
        unidades.add(new PlantaProceso("Planta Ensenada", "Puerto Varas", 1800));

        return unidades;
    }
}


