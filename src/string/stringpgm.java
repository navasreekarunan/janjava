package string;

public class stringpgm {

	private static String s3;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="hello";
		String s2="welcome";
		
		System.out.println(s1.concat(s2));
		System.out.println(2+4+s1+4+3);
		
		//concat()
		System.out.println(s1.concat(s2));
		System.out.println(2+4+s1+4+3);
		
		//equals()
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		
		System.out.println(s1.equalsIgnoreCase(s3));
		
		//contains()
		System.out.println(s2.contains("luminar"));
		
		//startswith and endswith
		System.out.println(s2.startsWith("welcome"));
		System.out.println(s2.endsWith("luminar"));
		
		//touppercase and endswith
		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		//trim
		System.out.println(s3);
		System.out.println(s3.trim());
		
		//length()
		System.out.println(s1.length());
		
		//chart()
		System.out.println(s1.charAt(2));
		
		//replace()
		System.out.println(s2.replace("hi", "hello"));
		
		//substring
		System.out.println(s2.substring(3,10));
		
		//toCharArray();
		
		char[] c=s1.toCharArray();
		for(char v:c)
		{
			System.out.println(v);
		}
		
		//split
		String[] st= s2.split(" ");
		for(@SuppressWarnings("unused") String data:st)
		{
			System.out.println();
		}

	}

}
