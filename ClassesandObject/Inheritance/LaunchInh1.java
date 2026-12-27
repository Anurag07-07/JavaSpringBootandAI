//Parent class // Super class // Base class
class Telusko
{
	int age;
	
	void disp()
	{
		System.out.println("Telusko has also Launched DevOps with AWS Course");
	}
	void course()
	{
		System.out.println("Telusko has Live courses");
	}
}

//Child class // sub class // derived class
class Alien extends Telusko
{
	//disp() ---> inherited methods
	void show()
	{ 
		age=10;
		System.out.println("Telusko age is "+ age);
	}
	void course()
	{
		System.out.println("Telusko has Live and Recorded  courses");
	}
	
}

public class LaunchInh1 
{

	public static void main(String[] args)
	{
		Alien alien=new Alien();
		alien.disp();
		alien.show();
		alien.course();
	}

}
