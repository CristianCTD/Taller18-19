public class Main {
    public static void main(String[] args) {
        Vehiculo moto = new MotoGestor("MOTO-1");
        AutoGestor auto = new AutoGestor("AUTO-1", 400.0);

        moto.conducir();
        auto.conducir();
        auto.cargar(200);
    }
}
