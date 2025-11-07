public class GestorReportes {
    private GeneradorReporte generador;

    public GestorReportes(GeneradorReporte generador) {
        this.generador = generador;
    }

    public void crearReporte(String datos, String rutaSalida) {
        generador.generar(datos, rutaSalida);
    }
}
