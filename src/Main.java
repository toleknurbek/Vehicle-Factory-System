import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleFactory factory = null;

        System.out.println("Көлік түрін таңдаңыз: 1-Авто, 2-Мото, 3-Жүк, 4-Автобус");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Маркасы: "); String brand = sc.nextLine();
                System.out.print("Моделі: "); String model = sc.nextLine();
                System.out.print("Жанармай түрі: "); String fuel = sc.nextLine();
                factory = new CarFactory(brand, model, fuel);
                break;
            case 2:
                System.out.print("Типі: "); String type = sc.nextLine();
                System.out.print("Қозғалтқыш көлемі: "); double engine = sc.nextDouble();
                factory = new MotorcycleFactory(type, engine);
                break;
            case 3:
                System.out.print("Жүк көтергіштігі: "); int weight = sc.nextInt();
                System.out.print("Ось саны: "); int axles = sc.nextInt();
                factory = new TruckFactory(weight, axles);
                break;
            case 4:
                System.out.print("Жолаушы орын саны: "); int seats = sc.nextInt();
                factory = new BusFactory(seats);
                break;
            default:
                System.out.println("Қате таңдау!");
        }

        if (factory != null) {
            IVehicle myVehicle = factory.createVehicle();
            myVehicle.drive();
            myVehicle.refuel();
        }

        sc.close();
    }
}