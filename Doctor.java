import java.util.*;
class Doctor {
    String codigo;
    String nombre;
    String especialidad;
    String horario;

    public Doctor(String codigo, String nombre, String especialidad, String horario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.horario = horario;
    }

    public boolean validacionCodigo(List<Doctor> doctores) {
        return doctores.stream().noneMatch(d -> d.codigo.equals(this.codigo));
    }

    @Override
    public String toString() {
        return "Doctor[" + codigo + ", " + nombre + ", " + especialidad + ", " + horario + "]";
    }
}