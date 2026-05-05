package basicprograms;

import java.util.Scanner;
public class evenoddsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int evenSum = 0;
        int oddSum = 0;

        for(int i=1;i<=10;i++){
            int num = sc.nextInt();

            if(num % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }

        System.out.println("Even Sum = " + evenSum);
        System.out.println("Odd Sum = " + oddSum);
        sc.close();
	}

}
