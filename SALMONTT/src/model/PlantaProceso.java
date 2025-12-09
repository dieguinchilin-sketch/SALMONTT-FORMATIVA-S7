package model;

// Subclase que hereda de UnidadOperativa
public class PlantaProceso extends UnidadOperativa {

    private int capacidadProceso;

    public PlantaProceso(String nombre, String comuna, int capacidadProceso) {
        super(nombre, comuna);
        this.capacidadProceso = capacidadProceso;
    }

    public int getCapacidadProceso() {
        return capacidadProceso;
    }

    @Override
    public String mostrarInformacion() {
        return "PlantaProceso{nombre='" + nombre + '\'' +
                ", comuna='" + comuna + '\'' +
                ", capacidadProceso=" + capacidadProceso +
                "}";
    }
}


