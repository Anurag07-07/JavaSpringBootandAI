/**
 * 
 * Whenever a Contructor call inside that first super is called it means if class is child class
 * then parent contructor call first then child but we have to keep in mind that parent constructor not 
 * inherited in child
 * 
 * 
 */

class Father{
    Father(){
        System.out.println("I am Father");
    }
}

class Child extends Father{
    Child(){
        //super()
        System.out.println("I am Child");
    }
}

public class FatherChildExample {
    public static void main(String[] args) {
        // Child c1 = new Child();
        Father c1 = new Child(); //We can use this also why ? Polymorphism
    }
}
