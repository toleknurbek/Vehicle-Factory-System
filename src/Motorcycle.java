public class Motorcycle implements IVehicle {
    private String type;
    private double engineCapacity;

    public Motorcycle(String type, double engineCapacity) {
        this.type = type;
        this.engineCapacity = engineCapacity;
    }

    @Override
    public void drive() { System.out.println(type + " мотоциклі қозғалды."); }
    @Override
    public void refuel() { System.out.println("Мотоциклге бензин құйылды."); }
}