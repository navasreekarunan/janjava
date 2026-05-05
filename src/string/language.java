package string;
import java.util.Scanner;
public class language {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        if(str.endsWith("language")) {
            System.out.println("Ends with 'language'");
        } else {
            System.out.println("Does not end with 'language'");
            sc.close();
        }
	}

}
