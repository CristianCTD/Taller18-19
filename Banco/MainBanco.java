public class MainBanco {
    public static void main(String[] args) {
        Transferencia transfer = new ServicioTransferencias();
        Retiros retiros = new ServicioRetiros();
        Pagos pagos = new ServicioPagos();

        transfer.transferir("ACC1", "ACC2", 150.0);
        retiros.retirar("ACC1", 50.0);
        pagos.pagarFactura("ACC1", "FAC-123", 200.0);
    }
}
