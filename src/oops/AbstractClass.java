package oops;

abstract class Bike
{
	abstract public void speedlimit();
	public void bikeclr()
	{
		System.out.println("Black");
	}
	
	
}
class Honda extends Bike
{

	@Override
	public void speedlimit()
	{
		System.out.println("speed limit of honda");
		
	}

	public void hondamthd()
	{
		System.out.println("After every 1500km"
				+ "");
		
	}
	
}


public class AbstractClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Honda ob=new Honda();
		ob.speedlimit();
		ob.bikeclr();
		ob.hondamthd();
		
		

	}

}
