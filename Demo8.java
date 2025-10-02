package javabasics;

import java.util.Scanner;

public class Demo8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// convert km to meters 
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number you want to convert");
		double km = sc.nextDouble();
		double m = km * 1000;
		System.out.println( km + " kilometer is " + m + " meter ");
		
	}

}
