package basicprograms;

import java.util.Scanner;
public class countofnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int pos = 0, neg = 0, zero = 0;
        int choice;

        do 
        {
            int num = sc.nextInt();

            if(num > 0)
                pos++;
            else if(num < 0)
                neg++;
            else
                zero++;

            System.out.println("Continue? (1-Yes / 0-No)");
            choice = sc.nextInt();

        } 
        while(choice == 1);

        System.out.println("Positive = " + pos);
        System.out.println("Negative = " + neg);
        System.out.println("Zero = " + zero);
        sc.close();
	}

}
