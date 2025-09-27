public class Tesla implements ElectricCar {
    @Override
    public void charge() {
        System.out.println("Tesla charged...");
    }
    @Override
    public  void drive() {
        System.out.println("Tesla is driving ");
    }
}