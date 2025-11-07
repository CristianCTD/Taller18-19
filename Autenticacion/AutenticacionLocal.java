import java.util.HashMap;
import java.util.Map;

public class AutenticacionLocal implements Autenticacion {
    private Map<String, String> usuarios = new HashMap<>();

    public AutenticacionLocal() {
        
        usuarios.put("juan", "1234");
        usuarios.put("ana", "abcd");
    }

    @Override
    public boolean autenticar(String usuario, String clave) {
        String pass = usuarios.get(usuario);
        boolean ok = pass != null && pass.equals(clave);
        System.out.println("AutenticacionLocal para " + usuario + ": " + ok);
        return ok;
    }
}
