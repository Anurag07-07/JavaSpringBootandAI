/**
 * If we Dont intialized any constructor by default it has zero paramterized constructor which invoked
 * Constructor Overloading when multiple constructor with different parameter are intialized
 * By default super method is there 
 * in one condition super is not there when this() is there  
 * this() is used to call constructor in same class with no param
 * this(some param) is used to call constructor in same class with some param
 * Constructor Chaining means one constructor call another constructor  
 */
class  Employee{
    private int id;
    private String name;
    
    
    Employee(int id,String name){
        System.out.println("Paramerterized Constructor");
        this.id = id;
        this.name = name;
    }

    Employee(){
        System.out.println("Zero Param Constructor");
        id = 1;
        name = "AJ";
    }

    String getName(){
        return this.name; 
    }

    int getId(){
        return this.id;
    }
    
}

public class Construct {
    public static void main(String[] args) {
        // Employee emp1 = new Employee(1, "Anurag raj");
        Employee emp1 = new Employee();
        System.out.println(emp1.getId());
        System.out.println(emp1.getName());
    }    
}

