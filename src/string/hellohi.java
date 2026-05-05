package string;
import java.util.Scanner;
public class hellohi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter string: ");
        String str = sc.nextLine();

        String result = str.replace("Hello", "Hi");

        System.out.println(result);
        sc.close();
        
	}

}
