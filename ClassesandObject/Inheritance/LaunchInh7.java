class Animal
{
	static int age;
	
	static void disp()
	{
		age=44;
		System.out.println("Animal static method");
	}
	void show()
	{
		System.out.println("Show of Animal");
	}
	
}

class Deer extends Animal
{
	
//	static void disp()
//	{
//		age=44;
//		System.out.println("Animal static method");
//	}
	//@Override
	static void disp()
	{
		System.out.println("Deer Disp method");
	}
	
	@Override
	void show()
	{
		System.out.println("Show of Deer");
	}
}

public class LaunchInh7 
{
	public static void main(String[] args) 
	{
//		Deer deer=new Deer();
//		deer.disp();
//		Deer.disp();
//		Deer.age=18;
		
		Animal animal=new Deer();
		
		animal.disp(); //Method Hidden of parent class and child class method treated as specialized method 
		((Deer)(animal)).disp();

	}

}
