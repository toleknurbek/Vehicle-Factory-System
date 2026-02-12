public class Bus implements IVehicle {
    private int passengerSeats;

    public Bus(int passengerSeats) {
        this.passengerSeats = passengerSeats;
    }

    @Override
    public void drive() {
        System.out.println("Автобус бағыт бойынша қозғалды. Жолаушылар саны: " + passengerSeats);
    }

    @Override
    public void refuel() {
        System.out.println("Автобусқа газ (метан) құйылды.");
    }
}