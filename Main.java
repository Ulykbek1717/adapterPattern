public class Main {
    public static void main(String[] args) {
        PetrolCar toyota = new Toyota();
        ElectricCar tesla = new Tesla();
        ElectricCar adaptedToyota = new PetrolCarAdapter(toyota);

        tesla.drive();
        tesla.charge();

        System.out.println("          ");

        adaptedToyota.drive();
        adaptedToyota.charge();
    }
}