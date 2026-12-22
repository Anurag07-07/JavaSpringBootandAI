class Addition{
    int add(int n1,int n2){
        return n1+n2;
    }

    int add(int n1,int n2,int n3){
        return n1+n2+n3;
    }

    float add(float n1,float n2){
        return n1+n2;
    }

    double add(int n1,int n2,double n3){
        return n1+n2+n3;
    }

    double add(int n1,double n2,int n3){
        return n1+n2+n3;
    }
}

public class Methods {
    public static void main(String[] args) {
        System.out.println("Compile Time Polymorphism also called Method Overloading");
        Addition ad = new Addition();

        //Same name different logic, different arrangement of parameter (Method Overloading) return type doesn't matter
        //This resolve in compile time thats why is called Compile Time Polymorphism

        //Compile Time Polymorphism => False Polymorphism => Method Overloading
        //Runtime Time Polymorphism => True Polymorphism => Method Overriding
        
        System.out.println(ad.add(5.0f, 5.6f));
        System.out.println(ad.add(5, 5));
        System.out.println(ad.add(5, 5,5));
        System.out.println(ad.add(5, 5,5.56f));
        System.out.println(ad.add(5, 5.56f,5));
    }    
}
