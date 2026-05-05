package controlstatments;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=10,b=5;
		char c='*';
		switch(c)
		{
		case '+':System.out.println("Add="+(a+b));
		break;
		case '-':System.out.println("Sub="+(a-b));
		break;
		case '*':System.out.println("Mul="+(a*b));
		break;
		case '/': if(b==0)
		{
			System.out.println("not divisible by 0");
		}
		else
		{
			System.out.println("Div="+(a/b));
		}
		break;
		default:System.out.println("Invalid choice");
		}
	}
}

