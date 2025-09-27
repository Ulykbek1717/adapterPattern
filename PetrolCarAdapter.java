public class PetrolCarAdapter implements ElectricCar{
    private final PetrolCar fuelCar;

    public PetrolCarAdapter(PetrolCar fuelCar){
        this.fuelCar = fuelCar;
    }

    @Override
    public void drive(){
        fuelCar.drive();
    }

    @Override
    public void charge(){
        System.out.println("Adapter changes fuel into electricity");
        fuelCar.refuel();
    }
}