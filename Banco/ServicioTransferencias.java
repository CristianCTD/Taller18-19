public class ServicioTransferencias implements Transferencia {
    @Override
    public boolean transferir(String origen, String destino, double monto) {
        System.out.println("Transferencia de " + monto + " de " + origen + " a " + destino);
        return true;
    }
}
