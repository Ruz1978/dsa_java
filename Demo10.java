package javabasics;
import java.util.Scanner;

public class Demo10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Write a Java program that takes a number as input and prints its multiplication table up to 10.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter ur no");
		//imp fun sc.next everywhere it is used
		int multi = sc.nextInt();
		// multi+ " x no = " +  we added this for table look
		System.out.println( multi+ " x 1 = " +multi *1);
		System.out.println( multi+ " x 2 = " +multi *2);
		System.out.println( multi+ " x 3 = " +multi *3);
	
		System.out.println(   multi+ " x 4 = " + multi *4 );
		System.out.println( multi+ " x 5 = " +multi *5);
		System.out.println( multi+ " x 6 = " +multi *6);
		System.out.println( multi+ " x 7 = " +multi *7);
		System.out.println( multi+ " x 8 = " +multi *8);
		System.out.println( multi+ " x 9 = " +multi *9);
	
		System.out.println( multi+ " x 10 = " +multi *10);
	
	}

}
