package clases;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Paciente extends Persona {
    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private List<String> alergias;

    public Paciente() {
        alergias = new ArrayList<>();
    }

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("--- Agregar paciente ---");
        super.registrarDatos(sc);
        System.out.print("Número de historia clínica: ");
        this.numeroHistoriaClinica = sc.nextLine().trim();
        System.out.print("Sexo: ");
        this.sexo = sc.nextLine().trim();
        System.out.print("Grupo sanguíneo: ");
        this.grupoSanguineo = sc.nextLine().trim();

        System.out.print("¿Tiene medicamentos alérgicos? (s/n): ");
        String r = sc.nextLine().trim().toLowerCase();
        while (r.equals("s")) {
            System.out.print("Nombre medicamento: ");
            String med = sc.nextLine().trim();
            if (!med.isEmpty()) alergias.add(med);
            System.out.print("Agregar otro? (s/n): ");
            r = sc.nextLine().trim().toLowerCase();
        }
    }

    @Override
    public String imprimirDatosPersona(String datos) {
        System.out.println("--- Paciente ---");
        super.imprimirDatosPersona(datos);
        System.out.println("Historia clínica: " + numeroHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo sanguíneo: " + grupoSanguineo);
        if (alergias.isEmpty()) System.out.println("Alergias: Ninguna");
        else {
            System.out.println("Alergias:");
            for (String a : alergias) System.out.println(" - " + a);
        }
        return "";
    }

    public String getNumeroHistoriaClinica() { return numeroHistoriaClinica; }
    public void setNumeroHistoriaClinica(String numeroHistoriaClinica) { this.numeroHistoriaClinica = numeroHistoriaClinica; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getGrupoSanguineo() { return grupoSanguineo; }
    public void setGrupoSanguineo(String grupoSanguineo) { this.grupoSanguineo = grupoSanguineo; }
    public List<String> getAlergias() { return alergias; }
}
