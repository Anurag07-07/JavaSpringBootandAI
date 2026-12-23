class Student{
    private int age; // instance Variable

    //Setter
    void setAge(int age){
        if(age>0) this.age = age;
        else System.out.println("Invalid Age");
    }

    //Getter
    int getAge(){
        return this.age;
    }
}

public class LaunchEncap {
    public static void main(String[] args) {
        Student s1 = new Student();
        // s1.age = 18;
        s1.setAge(50);
        System.out.println(s1.getAge());
    }
}
