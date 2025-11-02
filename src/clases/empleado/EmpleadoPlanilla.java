package clases.empleado;

import java.util.Scanner;

public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajePorHoraExtra;

    public EmpleadoPlanilla() {}

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("--- Agregar empleado por planilla ---");
        super.registrarDatos(sc);
        System.out.print("Salario mensual: ");
        try {
            this.salarioMensual = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida, se pone 0.");
            this.salarioMensual = 0;
        }
        System.out.print("Porcentaje adicional por hora extra (ej: 0.25): ");
        try {
            this.porcentajePorHoraExtra = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida, se pone 0.");
            this.porcentajePorHoraExtra = 0;
        }
    }

    @Override
    public String imprimirDatosPersona(String datos) {
        System.out.println("--- Empleado por Planilla ---");
        super.imprimirDatosPersona(datos);
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("% por hora extra: " + porcentajePorHoraExtra);
        return datos;
    }

    public double getSalarioMensual() { return salarioMensual; }
    public void setSalarioMensual(double salarioMensual) { this.salarioMensual = salarioMensual; }
    public double getPorcentajePorHoraExtra() { return porcentajePorHoraExtra; }
    public void setPorcentajePorHoraExtra(double porcentajePorHoraExtra) { this.porcentajePorHoraExtra = porcentajePorHoraExtra; }
}
