// Clase de prueba
public class TestProfesor {
    public static void main(String[] args) {

        // Creamos un profesor y lo mostramos
        Profesor profesor = new Profesor("Ana", 1800, "Informática");
        profesor.mostrarInformacion();

        // Probamos un salario negativo: tiene que dar error
        try {
            profesor.setSalario(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Probamos el salario 0: es válido
        profesor.setSalario(0);
        profesor.mostrarInformacion();
    }
}
