import java.util.Scanner;
class UserInput{
		public static void main(String args[]){
			 
		     Scanner scan =new Scanner (System.in);
			 String fname ="";
			 System.out.print("Enter Your First Name:");
			 fname=scan.next();
			
			 String lname = "";
			 System.out.print("Enter Your LastName: ");
			 lname=scan.next();
			 
			 String gr = "";
			 System.out.print("Enter Your grade: ");
			 gr=scan.next();
			 
			 String dob = "";
			 System.out.print("Enter Your dob: ");
			 dob=scan.next();
			
			
			System.out.println("***********************");
			System.out.println("Student Information");
			System.out.println("***********************");
			System.out.println("First Name:"+fname);
			System.out.println("Last Name:"+lname);
			System.out.println("Grade:"+gr);
			System.out.println("Date Of Birth:"+dob);
			System.out.println("****************");
			System.out.println("****************");
			
			 
	    }
}
		 