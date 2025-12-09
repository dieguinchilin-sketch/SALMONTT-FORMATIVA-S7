package ui;

import data.GestorUnidades;
import model.UnidadOperativa;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Crear el gestor
        GestorUnidades gestor = new GestorUnidades();

        // Obtener la lista polimórfica
        List<UnidadOperativa> unidades = gestor.crearUnidadesDemo();

        // Mostrar por consola usando polimorfismo
        System.out.println("=== UNIDADES OPERATIVAS DE SALMONTT ===");
        for (UnidadOperativa u : unidades) {
            // Aquí se llama al mostrarInformacion() de cada subclase
            System.out.println(u.mostrarInformacion());
        }
    }
}


