package javabasics;

import java.util.Scanner;

public class Demo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// ask name of the user and print hello <name> have a good day
		System.out.println("what is your name");
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		System.out.println("hello " +  name  + " Have a good day");
	}

}
