public class MainAutenticacion {
    public static void main(String[] args) {
        Autenticacion local = new AutenticacionLocal();
        GestorAutenticacion gestorLocal = new GestorAutenticacion(local);
        gestorLocal.login("juan", "1234");

        Autenticacion oauth = new AutenticacionOAuth();
        GestorAutenticacion gestorOAuth = new GestorAutenticacion(oauth);
        gestorOAuth.login("user_oauth", "any");
    }
}
