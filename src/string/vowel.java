package string;
import java.util.Scanner;
public class vowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        char c = sc.next().charAt(0);

	        System.out.println("aeiou".contains(c+"") ? "Vowel" : "Not");
	        sc.close();

	}

}
