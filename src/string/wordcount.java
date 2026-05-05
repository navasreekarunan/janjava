package string;
import java.util.Scanner;
public class wordcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter string: ");
	        String str = sc.nextLine();

	        String[] words = str.split(" ");
	        System.out.println("Total words: " + words.length);
        sc.close();
	}

}
