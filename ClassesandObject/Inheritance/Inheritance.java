/**
 * Animal acquire property of Vehicle 
 * we use extends keyword to inherit property from Vehicle
 * 
 * Method we directly inherit from parent and we cant modify it in child is called inherited method
 * Method we directly inherit from parent and we modify it in child is called Overiding method
 * Method that we intialized in child class is specialized method
 * 
 */

//Parent Super Base Class
class User{
    int age;
    //overRiden Method 
    void work(){
        System.out.println("User work");
    }
}

//Child Sub Derived Class
class Employee extends User{
    void empwork(){
        age = 45;
        System.out.println("Employee Work");
        System.out.println("The Age of Employee is "+age);
    }

    //overiding method
    void work(){
        System.out.println("Employee work");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Employee a1 = new Employee();
        a1.work();
        a1.empwork();
    }    
}
