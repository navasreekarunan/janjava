package oops;

interface Car
{
	public void speedlimit();
	void startEngine();
}
interface Carshop
{
	void shopdetails();
}


class swift implements Car
{

	@Override
	public void speedlimit() {
		System.out.println("swift speedlimit");
		
	}

	@Override
	public void startEngine() {
		System.out.println("swift start engine");
		
	}
	
}
class bmw implements Car
{

	@Override
	public void speedlimit() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		
	}
	
}

public class newinterfaceprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	
}
