package oops;

public class methodOverloading {

	public static void main(String[] args)
	{
		
		methodOverloading ob=new methodOverloading();
		ob.add(20,30);
		ob.add(20.0,10);
		ob.add(30,3.5);
		ob.add(20,30,50);
		

	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,int c)
	{
		int add=a+b+c;
		System.out.println("add="+add);
	}
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
				
	}
	public void add(double a,int b)
	{
		double c=a+b;
		System.out.println(c);
		
	}
}
