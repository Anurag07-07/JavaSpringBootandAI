public class Operators {
    public static void main(String[] args) {
        
        //Typecasting

        //Implicit Type Casting or Numeric Type Promotion
        int a = 45;
        double b = a;
        System.out.println(b);

        //Explicit Type Casting Maybe loss of Data
        int c = (int)b;
        System.out.println(c);

        //Operators
        
        //Increment and Decrement
        int num1 = 56;
        //Post
        num1++;
        System.out.println(num1);
        num1--;
        System.out.println(num1);
        //Pre
        ++num1;
        System.out.println(num1);
        --num1;
        System.out.println(num1);


        int num2 = 5;
        int num3 = num2++ + --num2 - num2++ - num2-- + ++num2 + ++num2;
        System.out.println(num3);


        //Arithmatic
        System.out.println(4+5);
        System.out.println(4-5);
        System.out.println(4/5);
        System.out.println(4*5);
        System.out.println(4%5);

        //Relational (Boolean Result)
        System.out.println(num1>num2);
        System.out.println(num1>=num2);
        System.out.println(num1==num2);
        System.out.println(num1<=num2);
        System.out.println(num1<num2);

        //Compound Assignment 
        int num4 = 5;
        num4+=6;
        System.out.println(num4);

        //Logical (Boolean)
        System.out.println((10==910) && (10<=10));
        System.out.println((10==910) || (10<=10));
        System.out.println(!((10==910) || (10<=10)));

        //Conditional
        int temp = -15;
        if (temp>=25) {
            System.out.println("Too Hot Weather");
        }else if (temp>15 && temp<25) {
            System.out.println("Nice Day");
        }else{
            System.out.println("Too Cold Weather");
        }
    }    
}
