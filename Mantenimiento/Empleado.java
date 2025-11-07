public class Empleado implements Limpieza {
    private String nombre;
    public Empleado(String nombre) { this.nombre = nombre; }
    @Override
    public void limpiar() {
        System.out.println(nombre + " limpia las instalaciones.");
    }
}
