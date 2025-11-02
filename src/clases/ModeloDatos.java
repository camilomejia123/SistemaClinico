package clases;

import java.util.ArrayList;
import clases.empleado.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModeloDatos {
    private Map<String, Paciente> pacientesByDni;
    private Map<String, Empleado> empleadosByDni;
    private Map<String, clases.empleado.Medico> medicosByDni;
    private List<CitaMedica> citas;

    public ModeloDatos() {
        pacientesByDni = new HashMap<>();
        empleadosByDni = new HashMap<>();
        medicosByDni = new HashMap<>();
        citas = new ArrayList<>();
    }

    public boolean registrarPaciente(Paciente p) {
        if (p == null || p.getDni() == null || p.getDni().isEmpty()) return false;
        if (pacientesByDni.containsKey(p.getDni())) return false;
        pacientesByDni.put(p.getDni(), p);
        return true;
    }

    public boolean registrarEmpleado(Empleado e) {
        if (e == null || e.getDni() == null || e.getDni().isEmpty()) return false;
        if (empleadosByDni.containsKey(e.getDni())) return false;
        empleadosByDni.put(e.getDni(), e);
        return true;
    }

    public boolean registrarMedico(clases.empleado.Medico m) {
        if (m == null || m.getDni() == null || m.getDni().isEmpty()) return false;
        if (medicosByDni.containsKey(m.getDni())) return false;
        medicosByDni.put(m.getDni(), m);
        empleadosByDni.put(m.getDni(), m);
        return true;
    }

    public Paciente buscarPacientePorDni(String dni) { return pacientesByDni.get(dni); }
    public Empleado buscarEmpleadoPorDni(String dni) { return empleadosByDni.get(dni); }
    public clases.empleado.Medico buscarMedicoPorDni(String dni) { return medicosByDni.get(dni); }

    public List<Paciente> listarPacientes() { return new ArrayList<>(pacientesByDni.values()); }
    public List<Empleado> listarEmpleados() { return new ArrayList<>(empleadosByDni.values()); }
    public List<clases.empleado.Medico> listarMedicos() { return new ArrayList<>(medicosByDni.values()); }

    public void registrarCita(CitaMedica c) { if (c != null) citas.add(c); }
    public List<CitaMedica> listarCitas() { return new ArrayList<>(citas); }
}
