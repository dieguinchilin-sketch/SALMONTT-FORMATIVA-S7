package model;

// Subclase que hereda de UnidadOperativa
public class CentroCultivo extends UnidadOperativa {

    private int toneladasProduccion;

    public CentroCultivo(String nombre, String comuna, int toneladasProduccion) {
        super(nombre, comuna);         // llama al constructor de UnidadOperativa
        this.toneladasProduccion = toneladasProduccion;
    }

    public int getToneladasProduccion() {
        return toneladasProduccion;
    }

    @Override
    public String mostrarInformacion() {
        return "CentroCultivo{nombre='" + nombre + '\'' +
                ", comuna='" + comuna + '\'' +
                ", toneladasProduccion=" + toneladasProduccion +
                "}";
    }
}


