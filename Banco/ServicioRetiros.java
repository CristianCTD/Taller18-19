public class ServicioRetiros implements Retiros {
    @Override
    public boolean retirar(String cuenta, double monto) {
        System.out.println("Retiro de " + monto + " desde cuenta " + cuenta);
        return true;
    }
}
