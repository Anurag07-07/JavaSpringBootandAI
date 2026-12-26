import java.util.Scanner;

class Farmer{
    float principalAmount;
    float timeDuration;
    float simpleInterest;
    
    static float rateOfInterest; // This is common in every Object so we create this using static 

    static{
        rateOfInterest = 5.4f; //Intialize the value
    }

    void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the loan amount required");
        principalAmount = sc.nextFloat();
        System.out.println("Enter the time required in Years to repay");
        timeDuration = sc.nextFloat();
    }

    void findSimpleInterest(){
        simpleInterest = (principalAmount*rateOfInterest*timeDuration)/100.0f;
    }

    void displaySimpleInterest(){
        System.out.println(simpleInterest);
    }
}
public class JavaStatic4 {
    public static void main(String[] args) {
        Farmer f1 = new Farmer();
        f1.input();;
        f1.findSimpleInterest();
        f1.displaySimpleInterest();
    }
}
