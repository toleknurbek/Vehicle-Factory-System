public class Truck implements IVehicle {
    private int capacity, axles;

    public Truck(int capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void drive() { System.out.println("Жүк көлігі (" + capacity + "кг) жолда."); }
    @Override
    public void refuel() { System.out.println("Дизель жанармайы құйылды."); }
}