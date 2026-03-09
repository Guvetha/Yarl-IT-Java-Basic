import java.util.Scanner;
class WaterBill{
	public static void main (String args[]){
		
		Scanner scan=new Scanner (System.in);
		
		System.out.print("Enter the unit:");
		int unit=scan.nextInt();
		
		if(1<=unit){
			if(unit<=1000){
				double amount=500;
				System.out.println("Your Waterbill is :"+amount);
			}
			else if(unit<=5000){
				double amount=500 +((unit-1000)*3);
				System.out.println("Your Waterbill is :"+amount);
			}
			else if(unit<=15000){
				double amount=500 +((4000*3))+((unit-5000)*8);
				System.out.println("Your Waterbill is :"+amount);
			}
			else {
				double tax=(500 +((4000*3))+(10000*8)+((unit-15000)*10))*0.05;
				double amount=(500 +((4000*3))+(10000*8)+((unit-15000)*10))+tax;
				System.out.println("Your Waterbill is :"+amount);
			}
			
		}
		else {
				System.out.println("Please Enter The Valid Unit");
		}		
	}
}