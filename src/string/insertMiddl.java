package string;
import java.util.Scanner;
public class insertMiddl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter main string: ");
        String str = sc.nextLine();

        System.out.print("Enter word to insert: ");
        String word = sc.nextLine();

        int mid = str.indexOf(" ");
        String result = str.substring(0, mid) + " " + word + str.substring(mid);

        System.out.println("Result: " + result);
        
        sc.close();

	}

}
