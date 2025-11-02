package clases.empleado;

import java.util.Scanner;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    public EmpleadoEventual() {}

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("--- Agregar empleado eventual ---");
        super.registrarDatos(sc);
        System.out.print("Honorarios por hora: ");
        try {
            this.honorariosPorHora = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida, se pone 0.");
            this.honorariosPorHora = 0;
        }
        System.out.print("Fecha término contrato: ");
        this.fechaTerminoContrato = sc.nextLine().trim();
    }

    @Override
    public String imprimirDatosPersona(String datos) {
        System.out.println("--- Empleado Eventual ---");
        super.imprimirDatosPersona(datos);
        System.out.println("Honorarios/hora: " + honorariosPorHora);
        System.out.println("Fecha término contrato: " + fechaTerminoContrato);
        return datos;
    }

    public double getHonorariosPorHora() { return honorariosPorHora; }
    public void setHonorariosPorHora(double honorariosPorHora) { this.honorariosPorHora = honorariosPorHora; }
    public String getFechaTerminoContrato() { return fechaTerminoContrato; }
    public void setFechaTerminoContrato(String fechaTerminoContrato) { this.fechaTerminoContrato = fechaTerminoContrato; }
}
