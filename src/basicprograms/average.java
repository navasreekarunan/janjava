package basicprograms;

import java.util.Scanner;

public class average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int sum = 0;

        for(int i=1;i<=10;i++){
            int num = sc.nextInt();
            sum += num;
        }

        double avg = sum / 10.0;
        System.out.println("Average = " + avg);
        sc.close();
	}

}
