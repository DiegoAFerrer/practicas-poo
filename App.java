import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception{
        ArrayList<Computer> computers;
        
        Computer desk = new Desktop("AX10", "akesi", "Ubuntu", 5.2);
        Computer lap = new Laptop("BY20", "waso", "Windows", 300, 5.00);
        Computer note = new Notebook("CZ30", "soweli", "MacOS", 150, 3.00);

        computers.add(desk);
        computers.add(lap);
        computers.add(note);
        
        System.out.println("No. \t Modelo \t Marca \t SO \t Tipo");
        for (Computer computer : computers) {
            
    
        }


    }
}
