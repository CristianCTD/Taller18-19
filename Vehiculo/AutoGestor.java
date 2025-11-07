public class AutoGestor implements Vehiculo, Carga {
    private String id;
    private double capacidadKg;

    public AutoGestor(String id, double capacidadKg) {
        this.id = id;
        this.capacidadKg = capacidadKg;
    }

    @Override
    public void conducir() {
        System.out.println("Auto " + id + " conduciendo.");
    }

    @Override
    public boolean cargar(double pesoKg) {
        if (pesoKg <= capacidadKg) {
            System.out.println("Auto " + id + " cargó " + pesoKg + " kg.");
            return true;
        }
        System.out.println("Auto " + id + " no puede cargar " + pesoKg + " kg (máx " + capacidadKg + ").");
        return false;
    }
}
