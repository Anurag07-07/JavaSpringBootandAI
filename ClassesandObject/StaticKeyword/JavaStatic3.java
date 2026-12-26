class Count{
    static int count = 0; //Only allocate one time 

    {
        count++; //Runs whenever a Constructor Call
    }

    int age; //Instance Variable 

    Count(int age){
        this.age = age;
    }
}
public class JavaStatic3 {
    public static void main(String[] args) {
        Count c1 = new Count(22);
        System.out.println(Count.count);
        Count c2 = new Count(23);
        System.out.println(Count.count);
        Count c3 = new Count(24);
        System.out.println(Count.count);
    }
}

