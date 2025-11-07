public class GestorArchivos {
    private Almacenamiento almacenamiento;

    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void guardarArchivo(String ruta, byte[] contenido) {
        almacenamiento.guardar(ruta, contenido);
    }

    public byte[] recuperarArchivo(String ruta) {
        return almacenamiento.recuperar(ruta);
    }
}
