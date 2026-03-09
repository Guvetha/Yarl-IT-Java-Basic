import java.util.Scanner;
 class WeekSelect{
	 public static void main (String args[]){
		 Scanner scan=new Scanner (System.in);
		 System.out.print("Enter the Number:");
		 int day=scan.nextInt();
		 
		 if(1==day|| 2==day || 3==day|| 4==day|| 5==day|| 6==day|| 7==day){
			 if(1==day){
				 System.out.println("This is Monday");
			 }
			  else if(2==day){
				 System.out.println("This is Tuesday");
			 }
			  else if(3==day){
				 System.out.println("This is Wednesday");
			 }
			 else if(4==day){
				 System.out.println("This is Thursday");
			 }
			 else if(5==day){
				 System.out.println("This is Friday");
			 }
			 else if(6==day){
				 System.out.println("This is Saturday");
			 }
			  else if(7==day){
				 System.out.println("This is Sunday");
			 }
			  
		 }
		 else{
			 System.out.println("Invalid day");
		     }
		 
	 }
 }
     