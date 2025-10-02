package javabasics;

import java.util.Scanner;

public class Demo11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Write a Java program to print the area and perimeter of a circle.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter ur number");
		double r = sc.nextDouble();
		double peri = 2*3.17*r;
		System.out.println("the perimeter of the given no is = " +peri);
	// for exponent and power use this 
	//	Math.pow(exponent/base , power)	
	    double area = 3.17* Math.pow(r, 2);
	    System.out.println("the area of the given no is= " +area);
		
		
		
		
		
		
		
		
		
	}

}
