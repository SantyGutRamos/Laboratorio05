import java.util.*;
class Operaciones {
    ArrayList<Doctor> doctores = new ArrayList<>();
    ArrayList<Paciente> pacientes = new ArrayList<>();
    ArrayList<Citas> citas = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // Registrar Doctor
    public void registrarDoctor() {
        System.out.print("Código doctor: ");
        String codigo = sc.nextLine();
        for (Doctor d : doctores) {
            if (d.codigo.equals(codigo)) {
                System.out.println("Error: Código repetido");
                return;
            }
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = sc.nextLine();
        System.out.print("Horario: ");
        String horario = sc.nextLine();

        doctores.add(new Doctor(codigo, nombre, especialidad, horario));
        System.out.println("Doctor registrado.");
    }

    // Registrar Paciente
    public void registrarPaciente() {
        System.out.print("Código paciente: ");
        String codigo = sc.nextLine();
        for (Paciente p : pacientes) {
            if (p.codigo.equals(codigo)) {
                System.out.println("Error: Código repetido");
                return;
            }
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt(); sc.nextLine();
        if (edad <= 0) {
            System.out.println("Edad inválida");
            return;
        }
        System.out.print("Documento: ");
        String documento = sc.nextLine();

        pacientes.add(new Paciente(codigo, nombre, edad, documento));
        System.out.println("Paciente registrado.");
    }

    // Crear Cita
    public void crearCita() {
        System.out.print("Código de cita: ");
        String codigo = sc.nextLine();
        for (Citas c : citas) {
            if (c.codigoCita.equals(codigo)) {
                System.out.println("Error: Código repetido");
                return;
            }
        }

        System.out.print("Código de paciente: ");
        String codPaciente = sc.nextLine();
        Paciente paciente = null;
        for (Paciente p : pacientes) {
            if (p.codigo.equals(codPaciente)) paciente = p;
        }
        if (paciente == null) {
            System.out.println("Paciente no encontrado");
            return;
        }

        System.out.print("Código de doctor: ");
        String codDoctor = sc.nextLine();
        Doctor doctor = null;
        for (Doctor d : doctores) {
            if (d.codigo.equals(codDoctor)) doctor = d;
        }
        if (doctor == null) {
            System.out.println("Doctor no encontrado");
            return;
        }

        System.out.print("Fecha (dd/MM/yyyy): ");
        String fecha = sc.nextLine();
        System.out.print("Hora (HH:mm): ");
        String hora = sc.nextLine();

        // Verificar disponibilidad del doctor
        for (Citas c : citas) {
            if (c.doctor.codigo.equals(doctor.codigo) && c.fecha.equals(fecha) && c.hora.equals(hora)) {
                System.out.println("Doctor ya tiene una cita a esa hora");
                return;
            }
        }

        citas.add(new Citas(codigo, paciente, doctor, fecha, hora));
        System.out.println("Cita creada.");
    }

    // Cambiar estado de una cita
    public void cambiarEstadoCita() {
        System.out.print("Código de la cita: ");
        String codCita = sc.nextLine();
        Citas cita = null;
        for (Citas c : citas) {
            if (c.codigoCita.equals(codCita)) {
                cita = c;
                break;
            }
        }
        if (cita == null) {
            System.out.println("Cita no encontrada.");
            return;
        }

        System.out.print("Nuevo estado (Pendiente, Atendida, Cancelada): ");
        String estado = sc.nextLine();
        if (!estado.equalsIgnoreCase("Pendiente") &&
            !estado.equalsIgnoreCase("Atendida") &&
            !estado.equalsIgnoreCase("Cancelada")) {
            System.out.println("Estado inválido.");
            return;
        }

        cita.estado = estado;
        System.out.println("Estado actualizado correctamente.");
    }

    // Mostrar todas las citas
    public void listarTodasCitas() {
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
            return;
        }
        for (Citas c : citas) System.out.println(c);
    }

    // Listar citas por doctor
    public void listarCitasPorDoctor() {
        System.out.print("Código del doctor: ");
        String codDoctor = sc.nextLine();
        boolean encontrado = false;
        for (Citas c : citas) {
            if (c.doctor.codigo.equals(codDoctor)) {
                System.out.println(c);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No hay citas para ese doctor.");
    }

    // Listar citas por paciente
    public void listarCitasPorPaciente() {
        System.out.print("Código del paciente: ");
        String codPaciente = sc.nextLine();
        boolean encontrado = false;
        for (Citas c : citas) {
            if (c.paciente.codigo.equals(codPaciente)) {
                System.out.println(c);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No hay citas para ese paciente.");
    }

    // Generar reporte
    public void generarReporte() {
        int atendidas = 0;
        int canceladas = 0;
        for (Citas c : citas) {
            if (c.estado.equalsIgnoreCase("Atendida")) atendidas++;
            if (c.estado.equalsIgnoreCase("Cancelada")) canceladas++;
        }
        System.out.println("Total citas atendidas: " + atendidas);
        System.out.println("Total citas canceladas: " + canceladas);
    }

    // Menú interactivo
    public void menu() {
        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Registrar Doctor");
            System.out.println("2. Registrar Paciente");
            System.out.println("3. Crear Cita");
            System.out.println("4. Generar Reporte");
            System.out.println("5. Listar Citas por Doctor");
            System.out.println("6. Listar Citas por Paciente");
            System.out.println("7. Listar Todas las Citas");
            System.out.println("8. Cambiar Estado de Cita");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch(opcion) {
                case 1 -> registrarDoctor();
                case 2 -> registrarPaciente();
                case 3 -> crearCita();
                case 4 -> generarReporte();
                case 5 -> listarCitasPorDoctor();
                case 6 -> listarCitasPorPaciente();
                case 7 -> listarTodasCitas();
                case 8 -> cambiarEstadoCita();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while(opcion != 0);
    }
}