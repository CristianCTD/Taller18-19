public class MotoGestor implements Vehiculo {
    private String id;
    public MotoGestor(String id) {
        this.id = id;
    }

    @Override
    public void conducir() {
        System.out.println("Moto " + id + " conduciendo.");
    }
}
