package OOPSFundmentals;
class Laptop{
    int ram = 16;
    String brand = "HP";
    
    public void Run(){
        System.out.println("Run Smooth");
    }
}

public class OOPS {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        System.out.println(l1.brand);
        System.out.println(l1.ram);
        
        l1.Run();
    }    
}
