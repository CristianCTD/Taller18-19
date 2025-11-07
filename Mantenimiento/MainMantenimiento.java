public class MainMantenimiento {
    public static void main(String[] args) {
        Tecnico tecnico = new Tecnico("Carlos");
        Empleado empleado = new Empleado("Luisa");

        tecnico.reparar();
        empleado.limpiar();
    }
}
