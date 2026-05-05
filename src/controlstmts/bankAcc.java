package controlstmts;

public class bankAcc {
	int accountNumber;
    String holderName;
    double balance;
    
    bankAcc(int accNo, String name, double bal)
    {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
    }
    
    void display()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("------------");
    }

    public static void main(String[] args)
    {
    	bankAcc acc1 = new bankAcc(101, "Anu", 5000.0);
    	bankAcc acc2 = new bankAcc(102, "Rahul", 7500.5);
    	bankAcc acc3 = new bankAcc(103, "Meera", 12000.75);

        // Display details
        acc1.display();
        acc2.display();
        acc3.display();
    }
}
