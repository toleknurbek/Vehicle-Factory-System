public class BusFactory extends VehicleFactory {
    private int passengerSeats;

    public BusFactory(int passengerSeats) {
        this.passengerSeats = passengerSeats;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengerSeats);
    }
}