public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Corolla", 2020, 45000.5);

        System.out.println("Company: " + myCar.getCompanyName());
        System.out.println("Model: " + myCar.getModelName());
        System.out.println("Year: " + myCar.getYear());
        System.out.println("Mileage: " + myCar.getMileage());
    }
}