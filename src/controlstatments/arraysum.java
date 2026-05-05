package controlstatments;
import java.util.Scanner;

public class arraysum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int[] ar=new int[6];
		int sum=0;
		for(int i=0;i<6;i++)
		{
			ar[i]=sc.nextInt();
			sum=sum+ar[i];
		}
		System.out.println("array sum="+sum);
		
		sc.close();
	}

}
