package string;
import java.util.Scanner;
public class reverseword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter string: ");
	        String str = sc.nextLine();

	        String[] words = str.split(" ");

	        for(int i = words.length - 1; i >= 0; i--)
	        {
	            System.out.print(words[i] + " ");
	            sc.close();
	        }
	}

}
