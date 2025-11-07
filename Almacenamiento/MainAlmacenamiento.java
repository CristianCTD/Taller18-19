public class MainAlmacenamiento {
    public static void main(String[] args) {
        Almacenamiento local = new AlmacenamientoLocal();
        GestorArchivos gestorLocal = new GestorArchivos(local);
        gestorLocal.guardar("doc1.txt", "Hola local".getBytes());

        Almacenamiento nube = new AlmacenamientoNube();
        GestorArchivos gestorNube = new GestorArchivos(nube);
        gestorNube.guardar("doc1.txt", "Hola nube".getBytes());

        byte[] rec = gestorNube.recuperar("doc1.txt");
        System.out.println("Contenido recuperado: " + (rec != null ? new String(rec) : "null"));
    }
}
