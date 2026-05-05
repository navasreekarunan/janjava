package oops;

import java.util.Scanner;

interface Bank
{
	void accountDetails();
	void balance();
	void withdraw(double amount);
	void deposit(double amount);
	
}

class SBI implements Bank
{
	double bal=10000;
	@Override
	public void accountDetails()
	{
		System.out.println("bank:SBI");
		System.out.println("AccountHolder:navasree");
		System.out.println("AccountNumber:12345678910");
		
	}

	@Override
	public void balance()
	{
		System.out.println("currentBalance:"+bal);
		
	}

	@Override
	public void withdraw(double amount)
	{
	if(amount<=bal)
	{
		bal=bal-amount;
		System.out.println("withdraw:"+amount);
	}
		
	}

	@Override
	public void deposit(double amount)
	{
	bal=bal+amount;
	System.out.println("deposited:"+amount);
		
	}
	
}

public class BankApplication
{

	public static void main(String[] args)
	{
	SBI ob=new SBI();
	char c;
	do
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter 1 for account details");
	System.out.println("Enter 2 for BalanceEnquiry");
	System.out.println("Enter 3 for Withdraw");
	System.out.println("Enter 4 for Deposit");
	int choice=sc.nextInt();
	sc.close();
	switch(choice)
	{
	case 1:ob.accountDetails();
	break;
	case 2:ob.balance();
	break;
	case 3:ob.withdraw(1500);
	break;
	case 4:ob.deposit(1000);
	break;
	default:System.out.println("invalid");
	}
	System.out.println("Do you want to continue");
	c=sc.next().charAt(0);
	}
	while(c=='y'||c=='y');
	
 
	}

}
