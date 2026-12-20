import java.util.Arrays;

public class Loops {
    public static void main(String[] args) {
        System.out.println("Hello This is Loops and Conditionals");

        //Loops

        //For Loop
        
        for (int i = 0; i < 5; i++) {
            System.out.print(" + ");
        }

        System.out.println();

        //While

        int[] arr = {1,2,3,4,5};
        int left = 0;
        int right = arr.length-1;
        while (left<=right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(arr));

        //Do while

        do {
            System.out.println("Always Run One Time");
        } while (false);
        

        //Nested Loops
        
        //Square
        System.out.println();
        for (int row = 1; row <= 5 ; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //Triangle
        System.out.println();
        for (int row = 1; row <= 5 ; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //Hollow Square
        System.out.println();
        int n = 5;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i==0 || j==0 || i==n-1 || j==n-1) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        //Switch 
        String day = "Sunday";
        switch (day) {
            case "Sunday":
                System.out.println("Wake at 6 am");
                break;
            case "Saturday":
                System.out.println("Wake at 6 am");
                break;
        
            default:
                System.out.println("Wake at 5.30 am");
                break;
        }
    }
}
