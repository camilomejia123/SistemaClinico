package clases;

public class CitaMedica {
    private Paciente paciente;
    private clases.empleado.Medico medico;
    private String servicio;
    private String fecha;
    private String hora;

    public CitaMedica(Paciente paciente, clases.empleado.Medico medico, String servicio, String fecha, String hora) {
        this.paciente = paciente;
        this.medico = medico;
        this.servicio = servicio;
        this.fecha = fecha;
        this.hora = hora;
    }

    public void imprimirCita() {
        System.out.println("--- CITA ---");
        System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido());
        System.out.println("Doctor: " + medico.getNombre() + " " + medico.getApellido() + " (Consultorio: " + medico.getNumeroConsultorio() + ")");
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fecha + " Hora: " + hora);
    }

    public Paciente getPaciente() { return paciente; }
    public clases.empleado.Medico getMedico() { return medico; }
}
