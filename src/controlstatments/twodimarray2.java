package controlstatments;
import java.util.Scanner;
public class twodimarray2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter number");
		Scanner sc=new Scanner(System.in);
		int [][] a=new int [3][2];
		for(int i=0;i<3;i++)
		{
			for (int j=0;j<2;j++)
			{
				a[i][j]=sc.nextInt();
				
			}
		}
		
		for(int[] st:a)
		{
			for(int v:st)
			{
				System.out.print(v+" ");
			}
			System.out.println();
			sc.close();
		}

	}

}
