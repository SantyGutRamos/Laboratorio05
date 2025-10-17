
public class Main {
    public static void main(String[] args) {
        Operaciones sistema = new Operaciones();

        // Datos de ejemplo
        sistema.doctores.add(new Doctor("D001", "Dr. Pérez", "Cardiología", "08:00-14:00"));
        sistema.doctores.add(new Doctor("D002", "Dra. López", "Pediatría", "09:00-15:00"));

        sistema.pacientes.add(new Paciente("P001", "Juan García", 30, "12345678"));
        sistema.pacientes.add(new Paciente("P002", "Ana Torres", 25, "87654321"));

        // Menú interactivo
        sistema.menu();
    }
}
