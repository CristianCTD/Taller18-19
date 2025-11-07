public class ReporteExcel implements GeneradorReporte {
    @Override
    public void generar(String datos, String rutaSalida) {
        System.out.println("Generando Excel en " + rutaSalida + " con datos: " + datos);
       
    }
}
