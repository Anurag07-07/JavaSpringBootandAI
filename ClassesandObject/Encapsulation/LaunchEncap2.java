class Employee{ //Plain Old Java Object (No Business Logic)
    private int id;
    private String name;
    private double salary;

    //Setter
    void setId(int id){
        this.id = id;
    }

    void setName(String name){
        this.name = name;
    }

    void setSalary(double salary){
        this.salary = salary;
    }

    //Getter
    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public double getSalary(){
        return this.salary;
    }
}

public class LaunchEncap2 {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        emp1.setId(1);
        emp1.setName("Anurag");
        emp1.setSalary(5000000.00000);

        //Print the Data
        System.out.println(emp1.getId());
        System.out.println(emp1.getName());
        System.out.println(emp1.getSalary());
    }
}
