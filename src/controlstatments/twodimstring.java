package controlstatments;
import java.util.Scanner;
public class twodimstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String[][] a = new String[3][2];

        System.out.println("Enter strings:");

       
        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 2; j++)
            {
                a[i][j] = sc.next();  
            }
        }

        // Output
        System.out.println("Output:");
        for(int i = 0; i < 3; i++)
        		{
            for(int j = 0; j < 2; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }


	}


