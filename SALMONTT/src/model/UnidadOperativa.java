package model;

// Superclase común para centros de cultivo y plantas de proceso
public abstract class UnidadOperativa {

    protected String nombre;
    protected String comuna;

    public UnidadOperativa(String nombre, String comuna) {
        this.nombre = nombre;
        this.comuna = comuna;
    }

    public String getNombre() {
        return nombre;
    }

    public String getComuna() {
        return comuna;
    }

    // Método que se usará de forma polimórfica
    public abstract String mostrarInformacion();

    // Para que System.out.println(u) también funcione
    @Override
    public String toString() {
        return mostrarInformacion();
    }
}

