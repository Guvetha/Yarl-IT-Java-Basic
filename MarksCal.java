import java.util.Scanner;
 class MarksCal{
	 public static void main (String args[]){
		 Scanner scan=new Scanner (System.in);
		 System.out.print("Enter the Marks:");
		 int marks=scan.nextInt();
		 
		 
	   if((marks>=0) && (100>=marks)){
		   if(marks>75){
			    System.out.println("A");
		   }
		    else if(marks>65){
			    System.out.println("B");
		   }
		   else if(marks>55){
			    System.out.println("C");
		   }
		   else if(marks>45){
			    System.out.println("D");
		   }
		    else {
			    System.out.println("F");
		   }
	   }
	   else {
			    System.out.println("Enter The Correct Marks");
	 }
 }
 }

 
 /*
 
          if((marks<=0) && (100>=marks)){
		  
	   
			    System.out.println("Enter The Correct Marks");
	 }
	 else {
	  if(marks>75){
			    System.out.println("A");
		   }
		    else if(marks>65){
			    System.out.println("B");
		   }
		   else if(marks>55){
			    System.out.println("C");
		   }
		   else if(marks>45){
			    System.out.println("D");
		   }
		    else {
			    System.out.println("F");
		   }
	   }
 }
 
 }
  */