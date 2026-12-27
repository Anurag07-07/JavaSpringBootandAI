class AeroPlane
{
	public void fly()
	{
		System.out.println("AeroPlane flies");
	}
	
	public void takeOff()
	{
		System.out.println("AeroPlane is taking off");
	}
}

class CargoPlane extends AeroPlane
{
	@Override
	public void fly()
	{
		System.out.println("CargoPlane flies at lower height");
	}
	
	@Override
	public void takeOff()
	{
		System.out.println("CargoPlane takes longer runway to takeOff");
	}
}

class FighterPlane extends AeroPlane
{
	@Override
	public void fly()
	{
		System.out.println("FighterPlane flies at higher height");
	}
	
	@Override
	public void takeOff()
	{
		System.out.println("FighterPlane takes shorter runway to takeOff");
	}
}

class PassengerPlane extends AeroPlane
{
	@Override
	public void fly()
	{
		System.out.println("PassengerPlane flies at medium height");
	}
	
	@Override
	public void takeOff()
	{
		System.out.println("PassengerPlane takes shorter medium to takeOff");
	}
}

class Airport
{
	public void permit(AeroPlane aeroPlane)//AeroPlane aeroPlane=new CargoPlane();
	{
		aeroPlane.fly(); //1:M ==> Polymorphsim
		
		aeroPlane.takeOff();
	}
}


public class LaunchInh9 
{

	public static void main(String[] args)
	{
		CargoPlane cp=new CargoPlane();
		
		FighterPlane fp=new FighterPlane();
		
		PassengerPlane pp=new PassengerPlane();
		
		Airport a=new Airport();
		a.permit(cp);
		a.permit(fp);
		a.permit(pp);
		
		
//		cp.fly();
//		cp.takeOff();
//		
//		fp.fly();
//		fp.takeOff();
//		
//		pp.fly();
//		pp.takeOff();

	}

}
