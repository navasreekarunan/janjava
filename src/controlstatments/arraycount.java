package controlstatments;
import java.util.Scanner;

public class arraycount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int num;
        int positive = 0, negative = 0, zero = 0;
        char choice = 'y';

        for(; choice == 'y' || choice == 'Y'; )
        {
            System.out.print("Enter a number: ");
            num = sc.nextInt();

            if(num > 0)
            {
                positive++;
            } 
            else if(num < 0)
            {
                negative++;
            } 
            else {
                zero++;
            }

            System.out.print("Do you want to continue (y/n): ");
            choice = sc.next().charAt(0);
        }

        System.out.println("Positive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);
        System.out.println("Zero numbers: " + zero);
        sc.close();
	}

}
