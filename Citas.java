class Citas {
    String codigoCita;
    Paciente paciente;
    Doctor doctor;
    String fecha, hora;
    String estado;

    public Citas(String codigoCita, Paciente paciente, Doctor doctor, String fecha, String hora) {
        this.codigoCita = codigoCita;
        this.paciente = paciente;
        this.doctor = doctor;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = "Pendiente";
    }

    @Override
    public String toString() {
        return codigoCita + " - Paciente: " + paciente.nombre + ", Doctor: " + doctor.nombre +
               ", Fecha: " + fecha + ", Hora: " + hora + ", Estado: " + estado;
    }
}