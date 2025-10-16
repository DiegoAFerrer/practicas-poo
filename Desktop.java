public class Desktop extends Computer{
    private double caseHeight;
    

    public Desktop(String model, String manufacturer, String operatingSystem, double caseHeight){
        super(model, manufacturer, operatingSystem);
        this.caseHeight = caseHeight;
    }

    public String getComputerType(){
        return "Computadora de Escritorio";
    }

    public int calculatePortabilityScore(){
        int x = (int) caseHeight;
        return 5 + x/20;
    }
    
}
