public class ReportePDF implements GeneradorReporte {
    @Override
    public void generar(String datos, String rutaSalida) {
        System.out.println("Generando PDF en " + rutaSalida + " con datos: " + datos);
    }
}
