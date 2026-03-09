import java.util.Scanner;
class Agecal{
		public static void main(String args[]){
			 
		     Scanner scan =new Scanner (System.in);
			 System.out.print("Enter Your age:");
			 int age=scan.nextInt();
			
			 if(0<age && age<=100){
				 if (age>=18){
					 System.out.println("Adults");
				 }
			     else{
					 System.out.println("child");
				 }
				 }
				 
			 else{
				 System.out.println("Invalid");
			 }
			 }
    }			
		 