public interface Almacenamiento {
    void guardar(String ruta, byte[] contenido);
    byte[] recuperar(String ruta);
}
