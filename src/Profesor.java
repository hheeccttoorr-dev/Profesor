// Clase Profesor con atributos privados y validaciones
public class Profesor {

    // Atributos privados
    private String nombre;
    private double salario;
    private String departamento;

    // Constructor: usa los setters para que también se validen los datos
    public Profesor(String nombre, double salario, String departamento) {
        setNombre(nombre);
        setSalario(salario);
        setDepartamento(departamento);
    }

    // Getters: devuelven el valor de cada atributo
    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    // Setters: comprueban el dato y, si es válido, lo guardan
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
        this.salario = salario;
    }

    public void setDepartamento(String departamento) {
        if (departamento == null || departamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El departamento no puede estar vacío");
        }
        this.departamento = departamento;
    }

    // Devuelve los datos del profesor en forma de texto
    @Override
    public String toString() {
        return "Profesor: " + nombre + ", salario: " + salario + ", departamento: " + departamento;
    }

    // Muestra los datos por pantalla
    public void mostrarInformacion() {
        System.out.println(toString());
    }
}
