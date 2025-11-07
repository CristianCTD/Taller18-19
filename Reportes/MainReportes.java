public class MainReportes {
    public static void main(String[] args) {
        GeneradorReporte pdf = new ReportePDF();
        GestorReportes gestorPdf = new GestorReportes(pdf);
        gestorPdf.crearReporte("Datos de ventas", "ventas.pdf");

        GeneradorReporte excel = new ReporteExcel();
        GestorReportes gestorExcel = new GestorReportes(excel);
        gestorExcel.crearReporte("Datos de ventas", "ventas.xlsx");
    }
}
