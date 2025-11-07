public class GestorArchivos {
    private Almacenamiento estrategia;

    public GestorArchivos(Almacenamiento estrategia) {
        this.estrategia = estrategia;
    }

    public void guardar(String nombre, byte[] datos) {
        estrategia.guardar(nombre, datos);
    }

    public byte[] recuperar(String nombre) {
        return estrategia.recuperar(nombre);
    }
}