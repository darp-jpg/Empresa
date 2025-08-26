import java.util.ArrayList;
import java.util.List;

public class Empresa {
private String nombre;
private List<Departamento> departamentos;


public Empresa(String nombre) {
    this.nombre = nombre;
    this.departamentos = new ArrayList();
}
    public void agregarDepartamento(String nombre, int numeroEmpleados) {
        Departamento depar = new Departamento(nombre, numeroEmpleados);
        departamentos.add(depar);
    }


    public void mostrarInformacion() {
        System.out.println("Empresa: " + nombre);
        System.out.println("Departamentos:");
        for (Departamento depar : departamentos) {
            System.out.println("- " + depar.getNombre() + " | Empleados: " + depar.getEmpleados());
        }
    }


    public static class Departamento {
        private String nombre;
        private int Empleados;

        public Departamento(String nombre, int Empleados) {
            this.nombre = nombre;
            this.Empleados = Empleados;
        }

        public String getNombre() {
            return nombre;
        }

        public int getEmpleados() {
            return Empleados;
        }
    }
}
