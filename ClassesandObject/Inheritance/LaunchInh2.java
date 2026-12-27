class Human  //extends Object
{
	private int age;
	
	void disp()
	{
		System.out.println("Humans are intelligent");
	}
}
class Employee extends Human
{
//	void disp()
//	{
//		//age=40; age is private in parents and didnt get inherited
//		//System.out.println("Employee works hard " + age + " years on average");
//		System.out.println("Employee works hard  on average");
//	}
}
class Student extends Employee //extends Human multiple inheritance is not allowed
{
	
}
//class Student extends Human
//{
//	
//}

public class LaunchInh2 
{

	public static void main(String[] args) 
	{
		Employee emp1=new Employee();
		emp1.disp();
		
		Student st1=new Student();
		st1.disp();
	
		

	}

}
