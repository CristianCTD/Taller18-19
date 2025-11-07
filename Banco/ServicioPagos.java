public class ServicioPagos implements Pagos {
    @Override
    public boolean pagarFactura(String cuenta, String facturaId, double monto) {
        System.out.println("Pago factura " + facturaId + " por " + monto + " desde cuenta " + cuenta);
        return true;
    }
}
