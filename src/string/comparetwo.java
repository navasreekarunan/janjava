package string;
import java.util.Scanner;
public class comparetwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        if(s1.equals(s2))
        {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
            sc.close();
        }

	}

}
