package javabasics;
import java .util.Scanner;


public class Demo20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a year");
		int year = sc.nextInt(); 
		Boolean isLeapyear(int year) {
	        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
		
		}
	        
	        if (isLeapyear (year)) {
			System.out.println(year +"is a leap yr");
		}
		else {
			System.out.println(year + "is not a leap yr");
		}
		
		
	    
	
	}

}
  