import java.util.Scanner;

public class LaunchScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        float n2 = sc.nextFloat();
        String s1 = sc.next();
        String s2 = sc.nextLine();
        
        System.out.println("The Sum is "+(n1+n2));
    }
}
