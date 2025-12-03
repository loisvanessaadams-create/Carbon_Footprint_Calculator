public class Vehicle extends EmissionSource {
    private FuelType fuelType;
    private double annualMileage;
    private double rateOfFuelConsumption;
    private double emissionFactor;
    private double engineSize;


    public Vehicle() {

    }
    public Vehicle(FuelType fuelType, double annualMileage,double rateOfFuelConsumption, double emissionFactor, double engineSize) {
        this.fuelType = fuelType;
        this.annualMileage = annualMileage;
        this.rateOfFuelConsumption = rateOfFuelConsumption;
        this.emissionFactor = emissionFactor;
        this.engineSize = engineSize;

    }

    public FuelType getFuelType() {
        return fuelType;
    }
    public void setFuelType(FuelType fuelType) {}
}
