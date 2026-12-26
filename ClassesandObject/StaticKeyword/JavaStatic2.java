/**
 * Instance variable created on every class execution
 * But Static Variable created only one time 
 */

class Alpha{
    static int num1;
    int num2;

    static
    {
        num1 = 4;
        System.out.println("Static Block");
    }

    { // Before constructor invoke this method is executed
        System.out.println("Java Block -> Non Static");
    }

    Alpha(){
        num2 = 45;
        System.out.println("Alpha Constructor");
    }

    static void disp1(){
        System.out.println("Static Display Method");
        System.out.println(num1);
    } 

    void disp2(){
        System.out.println("Non Static Display Method");
        System.out.println(num1);
        System.out.println(num2);
    }
}
public class JavaStatic2 {
    public static void main(String[] args) {
        System.out.println("Main Method");
        //When all the thing commented only main method call and Main Method Printed
        
        //When This Method Call The Variable and Method having static keyword intialized in heap memory 
        //No constructor calling no num2 no non static methods
        // Alpha.disp1();


        //When Object Created at that time num2 instance variable is intialized in heap memory disp2 instance method is allocated memory in method area
        // Alpha a1 = new Alpha();
        // System.out.println(a1.num2);
        // a1.disp2();
    }
}
