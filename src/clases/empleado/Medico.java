package clases.empleado;

import java.util.Scanner;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numeroConsultorio;

    public Medico() {}

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("--- Agregar doctor ---");
        super.registrarDatos(sc);
        System.out.print("Especialidad: ");
        this.especialidad = sc.nextLine().trim();
        System.out.print("Número de consultorio: ");
        this.numeroConsultorio = sc.nextLine().trim();
    }

    @Override
    public String imprimirDatosPersona(String datos) {
        System.out.println("--- Doctor ---");
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numeroConsultorio);
        return datos;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getNumeroConsultorio() { return numeroConsultorio; }
    public void setNumeroConsultorio(String numeroConsultorio) { this.numeroConsultorio = numeroConsultorio; }
}
