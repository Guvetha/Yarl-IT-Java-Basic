import java.util.Scanner;
class CurrentBill{
	public static void main (String args[]){
		
		Scanner scan=new Scanner (System.in);
		System.out.print("Enter the unit:");
		int unit=scan.nextInt();
		 
		if(1<=unit){
		    if(unit<=90){
				double amount=unit*3;
				System.out.println("Current Bill:"+ amount);
			}
			else if(unit<=150){
				double amount=(90*3)+((unit-90)*5);
				System.out.println("Current Bill:"+ amount);
			}
			else if(unit<=300){
				double amount=(90*3)+((150-90)*5)+((unit-150)*10);
				System.out.println("Current Bill:"+ amount);
			}
			else{
				double tax=((90*3)+((150-90)*5)+((300-150)*10)+((unit-300)*10))*0.03;
				double amount= ((90*3)+((150-90)*5)+((300-150)*10)+((unit-300)*10))+tax;
				System.out.println("Current Bill:"+ amount);
				
			}
		}
		else {
			System.out.println("Please Enter The Valid Unit");
		}
	}
 }