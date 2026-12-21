class Multiplication{
    double Mult(double num1,double num2){
        return num1*num2;
    }

    double Mult(int num1,double num2){
        return num1*num2;
    }
}
public class Multiply {

    //This is also possible but JVM first run main with String[] args
    //and this concept we called as Method Overloading
    //We Overload Main method in Java
    public static void main(String[] args) {
        Multiplication multi = new Multiplication();
        System.out.println(multi.Mult(45.56, 8956.55));
        System.out.println(multi.Mult(45, 8956.55));
    }
    public static void main(int[] args) {
        Multiplication multi = new Multiplication();
        System.out.println(multi.Mult(45.56, 8956.55));
        System.out.println(multi.Mult(45, 8956.55));
    }
    public static void main(int n1,int n2) {
        Multiplication multi = new Multiplication();
        System.out.println(multi.Mult(45.56, 8956.55));
        System.out.println(multi.Mult(45, 8956.55));
    }
}
