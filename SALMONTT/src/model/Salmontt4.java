package model;

public class Salmontt4 {

    // Atributos privados
    private String nombre;
    private String comuna;
    private int produccion;

    // Constructor
    public Salmontt4(String nombre, String comuna, int produccion) {
        this.nombre = nombre;
        this.comuna = comuna;
        this.produccion = produccion;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public int getProduccion() {
        return produccion;
    }

    public void setProduccion(int produccion) {
        this.produccion = produccion;
    }

    // toString para mostrar el objeto
    @Override
    public String toString() {
        return "Salmontt4{" +
                "nombre='" + nombre + '\'' +
                ", comuna='" + comuna + '\'' +
                ", produccion=" + produccion +
                '}';
    }
}
