package Contadores;

import java.util.ArrayList;

class Contador {

    String nombre;
    String rfc;
    int aniosExperiencia;
    double sueldoBase;
    int numeroClientes;
    String especialidad;

    public Contador(String nombre, String rfc, int aniosExperiencia, double sueldoBase, int numeroClientes, String especialidad) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.aniosExperiencia = aniosExperiencia;
        this.sueldoBase = sueldoBase;
        this.numeroClientes = numeroClientes;
        this.especialidad = especialidad;
    }

    public void calcularImpuestos() {
        System.out.println(nombre + " está calculando los impuestos de sus clientes.");
    }

    public void generarBalanceGeneral() {
        System.out.println(nombre + " está generando el balance general financiero.");
    }

    public void auditarEmpresa() {
        System.out.println(nombre + " está realizando una auditoría fiscal a una empresa.");
    }

    public void actualizarCedulaProfesional() {
        System.out.println(nombre + " está actualizando su cédula y constancia profesional.");
    }

    public void atenderCliente() {
        System.out.println(nombre + " está asesorando a un nuevo contribuyente.");
    }
}

class GestorTablaContadores {

    public static void guardarYMostrarTabla(ArrayList<Contador> listaContadores) {

        System.out.println("---------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s | %-13s | %-12s | %-12s | %-10s | %-20s\n", "NOMBRE", "RFC", "EXPERIENCIA", "SUELD. BASE", "CLIENTES", "ESPECIALIDAD");
        System.out.println("---------------------------------------------------------------------------------------------------------");

        for (Contador c : listaContadores) {

            System.out.printf("%-20s | %-13s | %-12d | $%-11.2f | %-10d | %-20s\n", 
                c.nombre, c.rfc, c.aniosExperiencia, c.sueldoBase, c.numeroClientes, c.especialidad);
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        Contador c1 = new Contador("Ana Gómez", "GOMA850101HDF", 8, 25000.50, 15, "Fiscal");
        Contador c2 = new Contador("Carlos Ruiz", "RUIC900202ABC", 5, 18500.00, 8, "Costos");
        Contador c3 = new Contador("Lucía Pérez", "PELU880303XYZ", 12, 34000.00, 22, "Auditoría");
        Contador c4 = new Contador("Miguel Torres", "TOMI920404DEF", 3, 15000.00, 5, "Finanzas");
        Contador c5 = new Contador("Sofía Morales", "MOSO870505GHI", 10, 29000.00, 19, "Impuestos");
        Contador c6 = new Contador("Jorge Ramírez", "RAJJ950606JKL", 2, 12000.00, 3, "Nomina");
        Contador c7 = new Contador("Elena Castro", "CAAE830707MNO", 15, 42000.00, 30, "Corporativo");
        Contador c8 = new Contador("Raúl Jiménez", "JIRA910808PQR", 6, 21000.00, 11, "Auditoría");
        Contador c9 = new Contador("Carmen Soto", "SOCA890909STU", 9, 27500.00, 14, "Fiscal");
        Contador c10 = new Contador("David Vargas", "VADA941010VWX", 4, 16500.00, 7, "Consultoría");

        ArrayList<Contador> misContadores = new ArrayList<>();

        misContadores.add(c1);

        misContadores.add(c2);

        misContadores.add(c3);

        misContadores.add(c4);

        misContadores.add(c5);

        misContadores.add(c6);

        misContadores.add(c7);

        misContadores.add(c8);

        misContadores.add(c9);

        misContadores.add(c10);

        c1.calcularImpuestos();
        c3.auditarEmpresa();
        System.out.println("\n--- Generando la tabla con los 10 objetos solicitada en la tarea ---\n");

        GestorTablaContadores.guardarYMostrarTabla(misContadores);
    }
}