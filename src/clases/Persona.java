package clases;

import java.util.Scanner;

public class Persona {
    private String dni;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String direccion;
    private String ciudad;

    public Persona() {}

    public void registrarDatos(Scanner sc) {
        System.out.print("DNI: ");
        this.dni = sc.nextLine().trim();
        System.out.print("Nombre: ");
        this.nombre = sc.nextLine().trim();
        System.out.print("Apellido: ");
        this.apellido = sc.nextLine().trim();
        System.out.print("Fecha de nacimiento (dd/MM/yyyy): ");
        this.fechaNacimiento = sc.nextLine().trim();
        System.out.print("Dirección: ");
        this.direccion = sc.nextLine().trim();
        System.out.print("Ciudad de procedencia: ");
        this.ciudad = sc.nextLine().trim();
    }

    public String imprimirDatosPersona(String datos) {
        StringBuilder sb = new StringBuilder(datos == null ? "" : datos);
        sb.append("DNI: ").append(dni).append("\n");
        sb.append("Nombre: ").append(nombre).append(" ").append(apellido).append("\n");
        sb.append("Fecha Nac.: ").append(fechaNacimiento).append("\n");
        sb.append("Dirección: ").append(direccion).append("\n");
        sb.append("Ciudad: ").append(ciudad).append("\n");
        System.out.println(sb.toString());
        return sb.toString();
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
}
