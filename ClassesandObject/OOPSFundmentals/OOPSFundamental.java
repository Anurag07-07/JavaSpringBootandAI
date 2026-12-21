package OOPSFundmentals;
class Student{
    int id; //Create in Heap

    void info(){
        id = 56;
        double avg = 56.26; //Create in Stack
        System.out.println(avg);
    }
}

class Calc{
    int num1; //Allocate in Heap Memory
    int num2;
    void add(){
        num1 = 4;
        num2 = 5;
        int res = num1+num2; 
        System.out.println("Result is "+res);
        //When Function Completed De allocate from stack frame
    }
}
public class OOPSFundamental {
    public static void main(String[] args) {
        System.out.println("Hello World");

        Student s1 = new Student(); //Object Creation is same as Instansiation
        System.out.println(s1.id); 

        s1.info();

        Calc c1 = new Calc(); //Allocate in Heap
        c1.add(); //Allocate in Stack 

        //When main function completed de allocate from stack frame
    }    
}
