public class MotorcycleFactory extends VehicleFactory {
    private String type;
    private double engine;

    public MotorcycleFactory(String type, double engine) {
        this.type = type;
        this.engine = engine;
    }

    @Override
    public IVehicle createVehicle() {
        return new Motorcycle(type, engine);
    }
}