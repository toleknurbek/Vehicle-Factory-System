public class Car implements IVehicle {
    private String brand, model, fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() { System.out.println("Автомобиль " + brand + " жолда."); }
    @Override
    public void refuel() { System.out.println(fuelType + " жанармайы құйылды."); }
}