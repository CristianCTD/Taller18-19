public class Main {
    public static void main(String[] args) {
        Almacenamiento local = new AlmacenamientoLocal();
        GestorArchivos gestorLocal = new GestorArchivos(local);
        gestorLocal.guardarArchivo("doc1.txt", "Hola local".getBytes());

        Almacenamiento nube = new AlmacenamientoNube();
        GestorArchivos gestorNube = new GestorArchivos(nube);
        gestorNube.guardarArchivo("doc1.txt", "Hola nube".getBytes());

        byte[] rec = gestorNube.recuperarArchivo("doc1.txt");
        System.out.println("Contenido recuperado: " + (rec != null ? new String(rec) : "null"));
    }
}
