//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            Empresa empresa = new Empresa("Nvidia");

            empresa.agregarDepartamento("Recursos Humanos", 20);
            empresa.agregarDepartamento("Desarrollo", 65);
            empresa.agregarDepartamento("Ventas", 45);

            empresa.mostrarInformacion();
    }
}