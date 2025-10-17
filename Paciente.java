import java.util.*;
class Paciente {
    String codigo;
    String nombre;
    int edad;
    String documento;

    public Paciente(String codigo, String nombre, int edad, String documento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    public boolean validarEdad() {
        return edad > 0;
    }

    public boolean validarDocumento(List<Paciente> pacientes) {
        return pacientes.stream().noneMatch(p -> p.documento.equals(this.documento));
    }

    public String toString() {
        return "Paciente[" + codigo + ", " + nombre + ", " + edad + ", " + documento + "]";
    }
}
