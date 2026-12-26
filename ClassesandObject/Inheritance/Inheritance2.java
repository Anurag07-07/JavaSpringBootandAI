/**
 * Private not inherited in child class 
 * Single level inheritence is allowed
 * Multi level inheritence is allowed
 * Hierarchical Level Inheritence is allowed
 * Object class is the parent of all class by default it is inherited 
 * Multiple Inheritance is not possible,it will lead to ambiguity to compiler  leading to compile time error and Diamond Shape Problem
 * Inheritence is a process of one class acquiring property and methods of another class
 * extends keyword is used to achieve inheritence 
 * It Promotes Code re usibilty
 * Multi is allowed multiple is not   
 * Cyclic Inheritence means child inherit parent and parent inherit child 
 * 
  */
class Human{ // extends Object
    private int age;

    void disp(){
        System.out.println("Humans are intelligent");
    }
}

class Employee extends Human{
    void disp(){
        // age = 40;
        // System.out.println("Employee works hard " + age + " years on average");
    }
}

class Studeent extends Human{
    
}

public class Inheritance2 {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        emp1.disp();    
    }    
}
