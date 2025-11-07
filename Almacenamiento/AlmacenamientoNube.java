import java.util.HashMap;
import java.util.Map;

public class AlmacenamientoNube implements Almacenamiento {
    private Map<String, byte[]> nube = new HashMap<>();
        
    @Override
    public void guardar(String ruta, byte[] contenido) {
        nube.put(ruta, contenido);
        System.out.println("Guardado en la nube: " + ruta);
    }
    
    @Override
    public byte[] recuperar(String ruta) {
        System.out.println("Recuperando desde la nube: " + ruta);
        return nube.get(ruta);
    }
}
