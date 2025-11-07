public class Tecnico implements Mantenimiento {
    private String nombre;
    public Tecnico(String nombre) { this.nombre = nombre; }
    public void reparar() {
        System.out.println(nombre + " realiza reparaciones.");
    }
}
