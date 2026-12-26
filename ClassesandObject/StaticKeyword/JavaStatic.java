/**
 * 
 * Static Variable allocate memory in Heap Memory 
 * JVM  execute first the class which has main method not the main method first
 */
public class JavaStatic {

    static int num1;

    static 
    {
        num1 = 45;
        System.out.println(num1);
        System.out.println("Static Block");
    }
    public static void main(String[] args) {
        System.out.println("Main Method");
    }    
}
