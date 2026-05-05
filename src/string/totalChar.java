package string;
import java.util.Scanner;
public class totalChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		  System.out.print("Enter string: ");
	        String str = sc.nextLine();

	        int count = 0;

	        for(int i = 0; i < str.length(); i++) {
	            if(str.charAt(i) != ' ') {   // skip space
	                count++;
	            }
	        }

	        System.out.println("Total characters (without spaces): " + count);
	        sc.close();
	}

}
