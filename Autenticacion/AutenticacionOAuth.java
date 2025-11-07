public class AutenticacionOAuth implements Autenticacion {
    @Override
    public boolean autenticar(String usuario, String clave) {
       
        System.out.println("AutenticacionOAuth: simulando autenticación para " + usuario);
        
        boolean ok = usuario != null && usuario.contains("oauth");
        System.out.println("AutenticacionOAuth para " + usuario + ": " + ok);
        return ok;
    }
}
