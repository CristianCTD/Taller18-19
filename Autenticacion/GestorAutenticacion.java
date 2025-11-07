public class GestorAutenticacion {
    private Autenticacion servicio;

    public GestorAutenticacion(Autenticacion servicio) {
        this.servicio = servicio;
    }

    public boolean login(String usuario, String clave) {
        return servicio.autenticar(usuario, clave);
    }
}
