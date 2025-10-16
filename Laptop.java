public class Laptop extends Computer implements PortableDevice{
    private int batteryCapacity;
    private double weight;

    public Laptop(String model, String manufacturer, String operatingSystem, int batteryCapacity, double weight) {
        super(model, manufacturer, operatingSystem);
        this.batteryCapacity = batteryCapacity;
        this.weight = weight;
    }

    public String getComputerType(){
        return "Laptop";
    }

    public int calculatePortabilityScore(){
        int x = (int) weight;
        return x;
    }

    public int getBatteryCapacity(){
        return this.batteryCapacity;
    }
}