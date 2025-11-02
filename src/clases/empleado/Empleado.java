package clases.empleado;

import java.util.Scanner;
import clases.Persona;

public class Empleado extends Persona {
    private String codigoEmpleado;
    private double horasExtras;
    private String fechaIngreso;
    private String area;
    private String cargo;

    public Empleado() {}

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("--- Agregar empleado ---");
        super.registrarDatos(sc);
        System.out.print("Código de empleado: ");
        this.codigoEmpleado = sc.nextLine().trim();
        System.out.print("Horas extras (número): ");
        try {
            this.horasExtras = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida, se pone 0.");
            this.horasExtras = 0;
        }
        System.out.print("Fecha de ingreso: ");
        this.fechaIngreso = sc.nextLine().trim();
        System.out.print("Área: ");
        this.area = sc.nextLine().trim();
        System.out.print("Cargo: ");
        this.cargo = sc.nextLine().trim();
    }

    @Override
    public String imprimirDatosPersona(String datos) {
        System.out.println("--- Empleado ---");
        super.imprimirDatosPersona(datos);
        System.out.println("Código: " + codigoEmpleado);
        System.out.println("Horas extras: " + horasExtras);
        System.out.println("Fecha ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
        return datos;
    }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public double getHorasExtras() { return horasExtras; }
    public void setHorasExtras(double horasExtras) { this.horasExtras = horasExtras; }
    public String getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(String fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
}
