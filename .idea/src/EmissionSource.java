public class EmissionSource {
    private String name;
    private String category;
    private double annualEmission;

    public EmissionSource() {

    }
    public EmissionSource(String name, String category, double annualEmission) {
        this.name = name;
        this.category = category;
        this.annualEmission = annualEmission;
    }

    public double CalcCarbonFootPrint() {
        return 0.23;
    }

    public String getName(){
        return name;

    }
    public String getCategory(){
        return category;

    }





}
