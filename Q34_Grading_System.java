/* College Grading System: 5 subjects ke marks lo, total, percentage, grade aur pass/fail calculate karo.
 Kisi bhi subject mein 40 se kam marks hone par fail. Q34_Grading_System.java*/
 import java.util.*;
 public class Q34_Grading_System
 {
	 public static void main(String[] args)
	 {
		 Scanner sc = new Scanner(System.in);
		 System.out.print("Enter your Name : ");
		 String name=sc.nextLine();
		 System.out.println("Your name is : " + name);
		 System.out.println("Enter the marks of all 5 Subject :- ");
		 double a=sc.nextDouble();
		 double b=sc.nextDouble();
		 double c=sc.nextDouble();
		 double d=sc.nextDouble();
		 double e=sc.nextDouble();
		 if(a>=40 && b>=40 && c>=40 && d>=40 && e>=40)
		 {
		 double total= a+b+c+d+e;
		 System.out.println("Your total marks : " + total);
		 double percentage =total/5;
		 System.out.println("Your total percentage : " + percentage);
		 if(percentage>=40)
		 {
		 if(percentage>=90)
		 {
			 System.out.println("Your grade is : A+");
			 
		 }
		 else if(percentage>=60 &&percentage<=89)
		 {
			    System.out.println("Your grade is : B+ ");
		 }
		 else if(percentage>=40 && percentage<=59)
		 {
			  System.out.println("Your grade is : c");
		 }
		 
		  System.out.println("Your result is pass");
		 }
		 else 
		 {
			 System.out.println("Your are fail");
			 
		 }
	 }
	 else
	 {
		 System.out.println("Your marks is low : Fail");
	 }
 }
 }	