package controlstatments;
import java.util.Scanner;

public class arraypgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] ar=new int[4];
		
		ar[0]=45;
		ar[1]=56;
		ar[2]=89;
		ar[3]=78;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		
		for(int i=0;i<4;i++)
		{
			ar[i]=sc.nextInt();
		}
		
		System.out.println("enter number");
		for(int i=0;i<4;i++)
		{
			System.out.println();
			sc.close();
		}
	}
}
