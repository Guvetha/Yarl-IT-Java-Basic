import java.util.Scanner;
class SalaryCal {
	public static void main (String args[]){
		 
		Scanner scan =new Scanner(System.in);
		
		System.out.print("Enter Your Salary:");
		int salary=scan.nextInt();
		double tax=0;
		if(0<salary) {
			if(salary>=100000){
				tax=salary*0.18;
				System.out.println("Your Tax Amount is : "+tax);
				System.out.println("Net Salary : "+(salary-tax));
			} 
			else{
				System.out.println("tax="+tax);
				System.out.println("Net Salary : "+salary);
			}
		}		 
		else{
			 System.out.println("Invalid Salary Amount");
			
		}	 
	 }
 }
 