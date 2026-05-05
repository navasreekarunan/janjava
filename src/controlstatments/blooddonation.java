package controlstatments;

public class blooddonation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int age=34;
		 int weight=56;
		 if(age>=18)
		 {
			 if(weight>=55)
			 {
				 System.out.println("Eligible for BloodDonation");
			 }
			 else
			 {
				 System.out.println("Not Eligible: You are underweight minimum weight is 55");
			 }
		 }
		else
		{
			System.out.println("Not Eligible:minimum agw is 18");
		}
	}
}
