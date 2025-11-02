import java.util.List;
import java.util.Scanner;
import clases.*;
import clases.empleado.*;

public class Procesos {
    private clases.ModeloDatos datosSistema;
    private Scanner entrada;

    public Procesos() {
        datosSistema = new clases.ModeloDatos();
        entrada = new Scanner(System.in);
        menu();
    }

    private void menu() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=== SISTEMA CLÍNICO - MENÚ ===");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Agregar empleado eventual");
            System.out.println("3. Agregar empleado por planilla");
            System.out.println("4. Agregar doctor");
            System.out.println("5. Agregar cita");
            System.out.println("6. Ver pacientes");
            System.out.println("7. Ver empleados (incluye doctores)"); 
            System.out.println("8. Ver doctores");
            System.out.println("9. Ver citas");
            System.out.println("10. Buscar por DNI");
            System.out.println("0. Salir del sistema");
            System.out.print("Elige una opción: ");
            try {
                opcion = Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida, intenta otra vez.");
                continue;
            }

            switch (opcion) {
                case 1: agregarPaciente(); break;
                case 2: agregarEmpleadoEventual(); break;
                case 3: agregarEmpleadoPlanilla(); break;
                case 4: agregarDoctor(); break;
                case 5: agregarCita(); break;
                case 6: verPacientes(); break;
                case 7: verEmpleados(); break;
                case 8: verDoctores(); break;
                case 9: verCitas(); break;
                case 10: buscarPorDni(); break;
                case 0: System.out.println("Chao — cerrando..."); break;
                default: System.out.println("Opción no válida."); 
            }
        }
        entrada.close();
    }

    private void agregarPaciente() {
        try {
            clases.Paciente pac = new clases.Paciente();
            pac.registrarDatos(entrada);
            boolean ok = datosSistema.registrarPaciente(pac);
            if (ok) System.out.println("Paciente agregado."); 
            else System.out.println("No se guardó. ¿DNI duplicado o dato faltante?");
        } catch (Exception e) {
            System.out.println("Error al agregar paciente: " + e.getMessage());
        }
    }

    private void agregarEmpleadoEventual() {
        try {
            clases.empleado.EmpleadoEventual ee = new clases.empleado.EmpleadoEventual();
            ee.registrarDatos(entrada);
            boolean ok = datosSistema.registrarEmpleado(ee);
            if (ok) System.out.println("Empleado eventual agregado.");
            else System.out.println("No se guardó. ¿DNI duplicado o dato faltante?");
        } catch (Exception e) {
            System.out.println("Error al agregar empleado eventual: " + e.getMessage());
        }
    }

    private void agregarEmpleadoPlanilla() {
        try {
            clases.empleado.EmpleadoPlanilla ep = new clases.empleado.EmpleadoPlanilla();
            ep.registrarDatos(entrada);
            boolean ok = datosSistema.registrarEmpleado(ep);
            if (ok) System.out.println("Empleado por planilla agregado.");
            else System.out.println("No se guardó. ¿DNI duplicado o dato faltante?");
        } catch (Exception e) {
            System.out.println("Error al agregar empleado por planilla: " + e.getMessage());
        }
    }

    private void agregarDoctor() {
        try {
            clases.empleado.Medico doc = new clases.empleado.Medico();
            doc.registrarDatos(entrada);
            boolean ok = datosSistema.registrarMedico(doc);
            if (ok) System.out.println("Doctor agregado.");
            else System.out.println("No se guardó. ¿DNI duplicado o dato faltante?");
        } catch (Exception e) {
            System.out.println("Error al agregar doctor: " + e.getMessage());
        }
    }

    private void agregarCita() {
        try {
            System.out.println("--- Agregar cita ---");
            System.out.print("DNI del paciente: ");
            String dniPac = entrada.nextLine().trim();
            clases.Paciente pac = datosSistema.buscarPacientePorDni(dniPac);
            if (pac == null) {
                System.out.println("Paciente no encontrado. Regístralo antes.");
                return;
            }
            System.out.print("DNI o nombre del doctor: ");
            String ident = entrada.nextLine().trim();
            clases.empleado.Medico encontrado = null;
            clases.empleado.Medico byDni = datosSistema.buscarMedicoPorDni(ident);
            if (byDni != null) encontrado = byDni;
            else {
                for (clases.empleado.Medico d : datosSistema.listarMedicos()) {
                    String full = (d.getNombre() + " " + d.getApellido()).trim();
                    if (full.equalsIgnoreCase(ident) || d.getNombre().equalsIgnoreCase(ident) || d.getApellido().equalsIgnoreCase(ident)) {
                        encontrado = d; break;
                    }
                }
            }
            if (encontrado == null) {
                System.out.println("Doctor no encontrado. Revisa la lista."); 
                return;
            }
            System.out.print("Servicio: ");
            String servicio = entrada.nextLine().trim();
            System.out.print("Fecha (dd/MM/yyyy): ");
            String fecha = entrada.nextLine().trim();
            System.out.print("Hora (HH:mm): ");
            String hora = entrada.nextLine().trim();

            clases.CitaMedica cita = new clases.CitaMedica(pac, encontrado, servicio, fecha, hora);
            datosSistema.registrarCita(cita);
            System.out.println("Cita guardada.");
        } catch (Exception e) {
            System.out.println("Error al agregar cita: " + e.getMessage());
        }
    }

    private void verPacientes() {
        List<clases.Paciente> lista = datosSistema.listarPacientes();
        if (lista.isEmpty()) { System.out.println("No hay pacientes."); return; }
        for (clases.Paciente p : lista) {
            p.imprimirDatosPersona(null);
            System.out.println("----------------------");
        }
    }

    private void verEmpleados() {
        List<Empleado> lista = datosSistema.listarEmpleados();
        if (lista.isEmpty()) { System.out.println("No hay empleados."); return; }
        System.out.println("(Se muestran empleados y doctores que están en planilla)"); 
        for (Empleado e : lista) {
            e.imprimirDatosPersona(null);
            System.out.println("----------------------");
        }
    }

    private void verDoctores() {
        List<clases.empleado.Medico> lista = datosSistema.listarMedicos();
        if (lista.isEmpty()) { System.out.println("No hay doctores."); return; }
        for (clases.empleado.Medico m : lista) {
            m.imprimirDatosPersona(null);
            System.out.println("----------------------");
        }
    }

    private void verCitas() {
        List<clases.CitaMedica> lista = datosSistema.listarCitas();
        if (lista.isEmpty()) { System.out.println("No hay citas."); return; }
        for (clases.CitaMedica c : lista) {
            c.imprimirCita();
            System.out.println("----------------------");
        }
    }

    private void buscarPorDni() {
        System.out.print("DNI: ");
        String dni = entrada.nextLine().trim();
        clases.Paciente pac = datosSistema.buscarPacientePorDni(dni);
        if (pac != null) { pac.imprimirDatosPersona(null); return; }
        Empleado empl = datosSistema.buscarEmpleadoPorDni(dni);
        if (empl != null) { empl.imprimirDatosPersona(null); return; }
        System.out.println("No se encontró nadie con ese DNI.");
    }
}
