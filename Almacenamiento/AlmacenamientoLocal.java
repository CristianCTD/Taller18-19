import java.util.HashMap;
import java.util.Map;

public class AlmacenamientoLocal implements Almacenamiento {
    private Map<String, byte[]> discoLocal = new HashMap<>();

    @Override
    public void guardar(String ruta, byte[] contenido) {
        discoLocal.put(ruta, contenido);
        System.out.println("Guardado en almacenamiento local: " + ruta);
    }

    @Override
    public byte[] recuperar(String ruta) {
        System.out.println("Recuperando desde almacenamiento local: " + ruta);
        return discoLocal.get(ruta);
    }
}